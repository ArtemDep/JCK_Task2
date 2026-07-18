package edu.innowise.task.composite;

import java.util.List;

public abstract class TextComponent {

    protected ComponentType type;

    protected TextComponent(ComponentType type) {
        this.type = type;
    }

    public ComponentType getType(){
        return type;
    }

    public void add(TextComponent component){
        throw new UnsupportedOperationException("cannot add element into " + type);
    }

    public void remove(TextComponent component){
        throw new UnsupportedOperationException("cannot remove element from " + type);
    }

    public List<TextComponent> getChildren(){
        throw new UnsupportedOperationException("cannot get children of " + type);
    }

    @Override
    public abstract String toString();
}
