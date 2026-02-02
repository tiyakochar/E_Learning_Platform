package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

import java.util.Date;
import java.util.List;

@Entity
public class Enrollment {
    @GeneratedValue
    @Id
    int e_id;
    @NotBlank
    int u_id;
    @NotBlank
    int c_id;

    Date enrollment_at;

    public Enrollment(int e_id, int u_id, int c_id, Date enrollment_at) {
        this.e_id = e_id;
        this.u_id = u_id;
        this.c_id = c_id;
        this.enrollment_at = enrollment_at;
    }

    public Enrollment() {
    }

    public Enrollment(int u_id, int c_id, Date enrollment_at) {
        this.u_id = u_id;
        this.c_id = c_id;
        this.enrollment_at = enrollment_at;
    }

    public int getE_id() {
        return e_id;
    }

    public void setE_id(int e_id) {
        this.e_id = e_id;
    }

    public int getU_id() {
        return u_id;
    }

    public void setU_id(int u_id) {
        this.u_id = u_id;
    }

    public int getC_id() {
        return c_id;
    }

    public void setC_id(int c_id) {
        this.c_id = c_id;
    }

    public Date getEnrollment_at() {
        return enrollment_at;
    }

    public void setEnrollment_at(Date enrollment_at) {
        this.enrollment_at = enrollment_at;
    }
}
