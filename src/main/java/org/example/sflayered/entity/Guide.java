package org.example.sflayered.entity;

import lombok.*;

@NoArgsConstructor
@ToString
@Getter
@AllArgsConstructor
@Setter

public class Guide {
    private String guideId;
    private String name;
    private String contactDetails;
    private String experienceLevel;
    private Double payFor;
    private String status;

}