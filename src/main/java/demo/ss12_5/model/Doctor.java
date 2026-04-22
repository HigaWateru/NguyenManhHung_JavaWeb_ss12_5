package demo.ss12_5.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Doctor {
    private String id, name, specialty, phone, address, avatar;
    private int experience;
}
