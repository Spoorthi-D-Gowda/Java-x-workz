class TelevisionExecutor {

    public static void main(String[] args) {
        Television obj = new Television();
        obj.addChannel("Star Plus");
        obj.addChannel("Zee TV");
        obj.addChannel("Colors");
        obj.addChannel("Sony TV");
        obj.addChannel("Sun TV");
        obj.addChannel("Udaya TV");
        obj.addChannel("Gemini TV");
        obj.addChannel("Asianet");
        obj.addChannel("Star Vijay");
        obj.addChannel("Zee Kannada");
        obj.addChannel("ETV Telugu");
        obj.addChannel("DD National");
        obj.addChannel("Cartoon Network");
        obj.addChannel("Pogo");
        obj.addChannel("Discovery");
        obj.addChannel("National Geographic");
        obj.addChannel("History TV18");

        obj.getChannels();
    }
}
