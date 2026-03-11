package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Shipment {

    @Id
    public int id;
    public String name;
    public String status;
}