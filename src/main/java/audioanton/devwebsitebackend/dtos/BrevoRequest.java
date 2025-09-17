package audioanton.devwebsitebackend.dtos;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BrevoRequest {
    private BrevoSender sender;
    private List<BrevoSender> to;
    private String subject, htmlContent;
}
