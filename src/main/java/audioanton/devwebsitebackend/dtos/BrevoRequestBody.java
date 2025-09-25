package audioanton.devwebsitebackend.dtos;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class BrevoRequestBody {
    private Map<String, String> sender, replyTo;
    private List<Map<String, String>> to;
    private String subject, htmlContent;
    private Map<String, String> headers;

    public void setSandboxed() {
        this.headers = Map.of("X-Sib-Sandbox", "drop");
    }
}
