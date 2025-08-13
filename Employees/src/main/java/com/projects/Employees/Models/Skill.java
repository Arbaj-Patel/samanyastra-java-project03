package com.projects.Employees.Models;

import jakarta.persistence.*;

@Entity
public class Skill {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer skillId;

        private String skillName;

    private boolean isDeleted = false;

    public Skill() {}

    public Skill(String skillName) {
        this.skillName = skillName;
    }



    public boolean getDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }


    public Integer getSkillId() {
        return skillId;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

}
