package com.hnkharade.harshad.jpaTutorial.dto;

import com.hnkharade.harshad.jpaTutorial.entities.type.BloodGroupType;
import lombok.Data;

@Data
public class CBloodGroupStatus {
    private final BloodGroupType bloodGroupType;
    private final Long count;

}
