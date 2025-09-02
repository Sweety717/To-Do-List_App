package msd.javaprogram.To_Do_List.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDto {
    private  Long id;
    private String description;
    private String status;
    private LocalDateTime createdAt;
}
