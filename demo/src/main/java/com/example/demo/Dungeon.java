package com.example.demo;

public class Dungeon {

    private Room[] rooms;

    public Dungeon() {
        rooms = new Room[] {
            new Room("A dark entry hall.", false, false),
            new Room("A room with an angry goblin!", true, false),
            new Room("A mystical puzzle chamber.", false, true),
            new Room("Treasure room!", false, false)
        };
    }

    public Room getRoom(int index) {
        if (index < 0 || index >= rooms.length) return null;
        return rooms[index];
    }

    public int size() {
        return rooms.length;
    }
}
