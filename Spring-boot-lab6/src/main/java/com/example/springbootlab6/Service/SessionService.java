package com.example.springbootlab6.Service;

import com.example.springbootlab6.Model.Session;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class SessionService {
    private final ArrayList<Session> sessions = new ArrayList<>();

    public ArrayList<Session> getSessions() { return sessions; }

    public void addSession(Session session) { sessions.add(session); }

    public boolean updateSession(String id, Session session) {
        for (int i = 0; i < sessions.size(); i++) {
            if (sessions.get(i).getId().equals(id)) {
                sessions.set(i, session);
                return true;
            }
        }
        return false;
    }

    public boolean deleteSession(String id) {
        for (int i = 0; i < sessions.size(); i++) {
            if (sessions.get(i).getId().equals(id)) {
                sessions.remove(i);
                return true;
            }
        }
        return false;
    }
    public ArrayList<Session> getSessionsByRoom(String room) {
        ArrayList<Session> result = new ArrayList<>();
        for (Session s : sessions) {
            if (s.getRoomNumber().equalsIgnoreCase(room)) result.add(s);
        }
        return result;
    }
    public boolean isRoomUsed(String room, LocalDateTime requestedTime) {
        for (Session s : sessions) {
            if (s.getRoomNumber().equalsIgnoreCase(room) && s.getTime().equals(requestedTime)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Session> getSessionsByDay(String day) {
        ArrayList<Session> result = new ArrayList<>();
        for (Session s : sessions) {
            if (s.getDay().equalsIgnoreCase(day)) {
                result.add(s);
            }
        }
        return result;
    }
    public boolean updateRoom(String sessionId, String newRoom) {
        for (Session s : sessions) {
            if (s.getId().equals(sessionId)) {
                s.setRoomNumber(newRoom);
                return true;
            }
        }
        return false;
    }


}
