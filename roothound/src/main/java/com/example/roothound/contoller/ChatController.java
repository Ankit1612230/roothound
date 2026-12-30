package com.example.roothound.contoller;
import com.example.roothound.agent.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    @Autowired
    private LogReaderAgent logReaderAgent;
    @Autowired
    private FixWriterAgent fixWriterAgent;
    @Autowired
    private RouterAgent routerAgent;

    @Autowired
    private ReportMakerAgent reportMakerAgent;

    @GetMapping("/chat")
    public String chat(@RequestParam(name = "message", defaultValue = "Say hello") String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
    @PostMapping("/logs")
    public String readLog(@RequestBody String log) {
        return logReaderAgent.read(log);
    }
    @Autowired
    private CauseFinderAgent causeFinderAgent;

    @PostMapping("/analyze")
    public String analyze(@RequestBody String log) {
        String summary = logReaderAgent.read(log);
        RouterAgent.Category category = routerAgent.route(summary);
        String cause = causeFinderAgent.findCause(
                "Problem type: " + category + ". " + category.hint + "\n\n" + summary);
        String fix = fixWriterAgent.writeFix(summary, cause);
        String details = "Category: " + category
                + "\n\nLog summary:\n" + summary
                + "\n\nRoot cause:\n" + cause
                + "\n\nSuggested fix:\n" + fix;

        return reportMakerAgent.writeReport(details);
    }

}