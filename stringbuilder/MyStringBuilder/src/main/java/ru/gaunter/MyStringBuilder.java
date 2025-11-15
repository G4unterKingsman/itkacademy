package ru.gaunter;

import java.util.Stack;

public class MyStringBuilder {	private char[] value;
    private char[] characters;
    private int length;
    private final Stack<String> history;
    private static final int INIT_SIZE = 16;

    public MyStringBuilder() {
        characters = new char[INIT_SIZE];
        length = 0;
        history = new Stack<>();
        saveState();
    }

    public MyStringBuilder(String initialText) {
        int neededSize = Math.max(INIT_SIZE, initialText.length());
        characters = new char[neededSize];
        length = initialText.length();
        System.arraycopy(initialText.toCharArray(), 0, characters, 0, length);
        history = new Stack<>();
        saveState();
    }

    private void saveState() {
        history.push(toString());
    }

    public MyStringBuilder append(String text) {
        if (text == null) {
            text = "null";
        }

        int textLength = text.length();
        resize(length + textLength);

        for (int i = 0; i < textLength; i++) {
            characters[length + i] = text.charAt(i);
        }
        length += textLength;

        saveState();
        return this;
    }

    public MyStringBuilder append(char character) {
        resize(length + 1);
        characters[length] = character;
        length++;
        saveState();
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        if (start < 0 || start > length || start > end) {
            throw new IndexOutOfBoundsException("Invalid range: " + start + " to " + end);
        }

        end = Math.min(end, length);
        int deleteLength = end - start;

        for (int i = end; i < length; i++) {
            characters[start + (i - end)] = characters[i];
        }
        length -= deleteLength;

        saveState();
        return this;
    }

    public MyStringBuilder reverse() {
        for (int i = 0; i < length / 2; i++) {
            char temp = characters[i];
            characters[i] = characters[length - 1 - i];
            characters[length - 1 - i] = temp;
        }
        saveState();
        return this;
    }

    public MyStringBuilder insert(int position, String text) {
        if (position < 0 || position > length) {
            throw new StringIndexOutOfBoundsException("Invalid position: " + position);
        }
        if (text == null) {
            text = "null";
        }

        int textLength = text.length();
        resize(length + textLength);

        for (int i = length - 1; i >= position; i--) {
            characters[i + textLength] = characters[i];
        }

        for (int i = 0; i < textLength; i++) {
            characters[position + i] = text.charAt(i);
        }
        length += textLength;

        saveState();
        return this;
    }

    public MyStringBuilder replace(int start, int end, String text) {
        if (start < 0 || start > length || start > end) {
            throw new StringIndexOutOfBoundsException("Invalid range: " + start + " to " + end);
        }
        if (text == null) {
            text = "null";
        }

        end = Math.min(end, length);
        int oldLength = end - start;
        int textLength = text.length();
        int newLength = length - oldLength + textLength;

        resize(newLength);

        if (textLength != oldLength) {
            int shift = textLength - oldLength;
            for (int i = length - 1; i >= end; i--) {
                characters[i + shift] = characters[i];
            }
        }

        for (int i = 0; i < textLength; i++) {
            characters[start + i] = text.charAt(i);
        }

        length = newLength;
        saveState();
        return this;
    }

    public boolean undo() {
        if (history.size() <= 1) {
            return false;
        }

        history.pop();
        String previous = history.peek();

        length = previous.length();
        resize(length);

        for (int i = 0; i < length; i++) {
            characters[i] = previous.charAt(i);
        }

        return true;
    }

    public char charAt(int index) {
        if (index < 0 || index >= length) {
            throw new StringIndexOutOfBoundsException("Index: " + index + ", Length: " + length);
        }
        return characters[index];
    }

    public int indexOf(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            return -1;
        }

        int searchLength = searchText.length();

        for (int i = 0; i <= length - searchLength; i++) {
            boolean found = true;
            for (int j = 0; j < searchLength; j++) {
                if (characters[i + j] != searchText.charAt(j)) {
                    found = false;
                    break;
                }
            }
            if (found) {
                return i;
            }
        }
        return -1;
    }


    private void resize(int requiredCapacity) {
        if (requiredCapacity > characters.length) {
            int newSize = Math.max(characters.length * 2, requiredCapacity);
            char[] newArray = new char[newSize];
            System.arraycopy(characters, 0, newArray, 0, length);
            characters = newArray;
        }
    }

    @Override
    public String toString() {
        return new String(characters, 0, length);
    }
}
