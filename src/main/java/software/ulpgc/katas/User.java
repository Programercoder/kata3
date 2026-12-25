package software.ulpgc.katas;

public record User(String name, Gender gender, byte[] picture) {

    public enum Gender {
        male, female
    }
}
