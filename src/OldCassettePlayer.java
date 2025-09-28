class OldCassettePlayer implements CassettePlayer {
    @Override
    public void playCassette(String cassetteName) {
        System.out.println("Playing music from cassette: " + cassetteName);
    }
}