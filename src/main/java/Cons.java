public class Cons implements ImmutableList {
    // ---BEGIN INSTANCE VARIABLES---
    public final int head;
    public final ImmutableList tail;
    // ---END INSTANCE VARIABLES---

    public Cons(final int head, final ImmutableList tail) {
        this.head = head;
        this.tail = tail;
    } // Cons

    public boolean equals(final Object other) {
        if (other instanceof Cons) {
            final Cons otherCons = (Cons) other;
            return head == otherCons.head && tail.equals(otherCons.tail);
        } else {
            return false;
        }
    } // equals

    @Override
    public int length() {
        return 1 + tail.length(); // every list will contain a nil and cons. we add 1 to the linkedlist to the tail to get the final length
    }

    @Override
    public int sum() {
        return head + tail.sum();
    }

    @Override
    public ImmutableList append(ImmutableList other) {
        return new Cons(head, tail.append(other)); // keep current head but replace tail with passed in tail from constructor
    }

    @Override
    public boolean contains(int value) {
        return head == value || tail.contains(value); // start at head first and check if value is the head, else go through the tail to find the value. if value exists then return true, otherwise false.
    }

     @Override public String toString() {
     return "Cons("+head +", " + tail+")";
     }

     public int hashCode() {
     return sum();
     } // hashCode
} // Cons