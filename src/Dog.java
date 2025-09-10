/**
 * Represents a basic dog that can fetch and speak
 */
 class Dog {
    // speak
    // run
    // catch
    private String speech = "Woof!";
    private String name = "Bark Choy";
    /**
     * Dog retrieves specified object.
     * @param thing what was thrown to the dog
     * @return the object picked up by the dog
     */
    public Object fetch(Object thing){
        return thing;
    }
    /**
     * Prints the dogs speech
     */
    public void speech() {
        System.out.println(speech);
    }


}
