package Tree.task20.task2028;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collection;
import java.util.List;

/* 
Построй дерево(1)
*/

public class CustomTree extends AbstractList<String> implements Serializable, Cloneable {
    private Entry<String> root;


    @Override
    public String get(int index) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String set(int index, String element) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String remove(int index) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void add(int index, String element) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<String> subList(int  fromIndex, int toIndex) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    protected void removeRange(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public boolean addAll(int index, Collection<? extends String> c) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getParent(String s){
        return "";
    }


    static class Entry<T> implements Serializable {
        String elementName;
        boolean availableToAddLeftChildren;
        boolean availableToAddRightChildren;
        Entry<T> parent;
        Entry<T>  leftChild;
        Entry<T> rightChild;

        public Entry(String elementKey){
            this.elementName = elementKey;
            this.availableToAddLeftChildren = true;
            this.availableToAddRightChildren = true;
        }

        public boolean isAvailableToAddChildren() {
            return availableToAddLeftChildren || availableToAddRightChildren;
        }
    }
}
