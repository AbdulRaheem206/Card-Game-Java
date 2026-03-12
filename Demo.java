public class Demo{

	public static void main(String args[])
{
	Deck deck=new Deck();
	deck.displayDeck();
	deck.shuffle();

	System.out.println();
	deck.displayDeck();

	Game game=new Game(4);
	String names[]={"Shahid","Hassan","Abu Bakar","Ahmed"};
	Game game1=new Game(names);
	
	System.out.println(game1);


}

}