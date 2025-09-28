class CassetteToMp3Adapter implements ModernPlayer {
    private final CassettePlayer cassettePlayer;
    private final String cassetteName;

    public CassetteToMp3Adapter(CassettePlayer cassettePlayer, String cassetteName) {
        this.cassettePlayer = cassettePlayer;
        this.cassetteName = cassetteName;
    }

    @Override
    public void playMusic() {
        System.out.println("Using Cassette → MP3 adapter...");
        cassettePlayer.playCassette(cassetteName);
    }
}
