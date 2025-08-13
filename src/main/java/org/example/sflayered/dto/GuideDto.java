package org.example.sflayered.dto;

import lombok.*;

@NoArgsConstructor
@ToString
@Getter
@AllArgsConstructor
@Setter

public class GuideDto {
    private String guideId;
    private String name;
    private String contactDetails;
    private String experienceLevel;
    private Double payFor;
    private String status;

}