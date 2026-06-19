public class BvcseUser
{
    public int id;
    public String name;
    public String password;
    public String additional;

    private BvcseChatRoom chatRoom;
    private String chatRoomName = "";

    public BvcseUser(BvcseServer server)
    {
        id = server.getUserId();
        name = "";
        password = "";
        additional = "";
    }

    public BvcseUser(int myId, String myName,
                     String myPassword, String myAdditional)
    {
        id = myId;
        name = myName;
        password = myPassword;
        additional = myAdditional;
    }

    public void setChatRoom(BvcseChatRoom room)
    {
        chatRoom = room;

        if (room != null)
            chatRoomName = room.name;
        else
            chatRoomName = "";
    }

    public BvcseChatRoom getChatRoom()
    {
        return chatRoom;
    }

    public void setChatRoomName(String roomName)
    {
        chatRoomName = roomName;
    }

    public String getChatRoomName()
    {
        return chatRoomName;
    }
}                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             