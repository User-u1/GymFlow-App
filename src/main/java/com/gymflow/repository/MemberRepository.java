package com.gymflow.repository;

import com.gymflow.model.Member;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MemberRepository {

    private ArrayList<Member> members = new ArrayList<>();

    private final String filePath = "data/members.txt";

    public MemberRepository() {
        loadMembers();
    }

    public void addMember(Member member) {
        members.add(member);
        saveMembers();
    }

    public ArrayList<Member> getAllMembers() {
        return members;
    }

    public Member findMemberById(int memberId) {
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                return member;
            }
        }

        return null;
    }

    public void updateMember(Member updatedMember) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberId() == updatedMember.getMemberId()) {
                members.set(i, updatedMember);
                saveMembers();
                return;
            }
        }
    }

    public void deleteMember(int memberId) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberId() == memberId) {
                members.remove(i);
                saveMembers();
                return;
            }
        }
    }

    private void saveMembers() {

        File file = new File(filePath);
        File directory = file.getParentFile();

        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            for (Member member : members) {
                writer.println(
                        member.getMemberId() + "|" +
                                member.getName() + "|" +
                                member.getEmail() + "|" +
                                member.getPhone() + "|" +
                                member.getMembershipType() + "|" +
                                member.getJoinDate());
            }

            if (writer.checkError()) {
                throw new IOException("Could not write member data.");
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not save members.", e);
        }
    }

    private void loadMembers() {

        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] details = line.split("\\|", -1);

                if (details.length == 6) {

                    try {
                        int id = Integer.parseInt(details[0]);

                        Member member = new Member(
                                id,
                                details[1],
                                details[2],
                                details[3],
                                details[4],
                                details[5]);

                        members.add(member);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid member record: " + line);
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not load members.", e);
        }
    }
}
