package edu.innowise.task.composite;

public class CharacterLeaf extends TextComponent{

    private final char value;

    public CharacterLeaf(char value){
        super(ComponentType.SYMBOL);
        this.value = value;
    }

    public boolean isLetter(){
        return Character.isLetter(value);
    }

    public boolean isPunctuation(){
        return (!Character.isLetterOrDigit(value) && !Character.isWhitespace(value));
    }

    @Override
    public String toString(){
        return String.valueOf(value);
    }
}
