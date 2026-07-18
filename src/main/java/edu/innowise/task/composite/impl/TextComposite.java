package edu.innowise.task.composite.impl;

import edu.innowise.task.composite.ComponentType;
import edu.innowise.task.composite.TextComponent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextComposite extends TextComponent {

    private final List<TextComponent> children = new ArrayList<>();

    public TextComposite(ComponentType type){
        super(type);
    }

    @Override
    public void add(TextComponent component){
        children.add(component);
    }

    @Override
    public void remove(TextComponent component){
        children.remove(component);
    }

    @Override
    public List<TextComponent> getChildren(){
        return Collections.unmodifiableList(children);
    }

    @Override
    public String toString(){
        StringBuilder builder = new StringBuilder();
        String delimiter = type.getDelimiter();

        for (int i = 0; i < children.size(); i++) {
            builder.append(children.get(i).toString());
            if (i < children.size() - 1){
                builder.append(delimiter);
            }
        }
        return builder.toString();
    }
}
