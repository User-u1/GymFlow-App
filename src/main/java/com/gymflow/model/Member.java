package com.gymflow.model;

/**
 * Represents a gym member and stores their personal
 * and membership information.
 */
public class Member {

    private int memberId;
    private String name;
    private String email;
    private String phone;
    private String membershipType;
    private String joinDate;

    // Creates a member using their ID and personal details.
    public Member(int memberId, String name, String email,
            String phone, String membershipType, String joinDate) {

        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipType = membershipType;
        this.joinDate = joinDate;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public String getJoinDate() {
        return joinDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }

    // Returns the member ID, name and membership type for display.
    @Override
    public String toString() {
        return memberId + " - " + name + " (" + membershipType + ")";
    }
}
