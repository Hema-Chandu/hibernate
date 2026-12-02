package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class laptops {
    @Id
    int id;
    int price;
    int ram;
}
