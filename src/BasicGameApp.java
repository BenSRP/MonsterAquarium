//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program
   //You can set their initial values too

   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;

	public BufferStrategy bufferStrategy;
	public Image santaPic;
	public Image pilgrimPic;
	public Image scaryPic;
	public Image candyPic;
	public Image turkeyPic;
	public Image cakePic;
	public Image winterPic;
	public Image applePic;


   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	private Santa claus;
	private Pilgrim thanks;
	private Scary jack;
	private Candycorn corn;
	private Turkey dinner;
	private Yulelog log;
	private apple evil;




	// Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}





		// Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {

		setUpGraphics();

		//variable and objects
		//create (construct) the objects needed for the game and load up
		santaPic = Toolkit.getDefaultToolkit().getImage("Claus.png"); //load the picture
		claus = new Santa(10, 100);
		pilgrimPic = Toolkit.getDefaultToolkit().getImage("Thanksgiver.png"); //load the picture
		thanks = new Pilgrim(50, 50);
		scaryPic = Toolkit.getDefaultToolkit().getImage("Pumpkin.png"); //load the picture
		jack = new Scary(100, 200);
		winterPic = Toolkit.getDefaultToolkit().getImage("winterbg.jpg"); //load the picture

		//foods
		candyPic = Toolkit.getDefaultToolkit().getImage("candycorn.png"); //load the picture
		corn = new Candycorn(400, 400);
		turkeyPic = Toolkit.getDefaultToolkit().getImage("turkey.png"); //load the picture
		dinner = new Turkey(500, 500);
		cakePic = Toolkit.getDefaultToolkit().getImage("cake.png"); //load the picture
		log = new Yulelog(600, 600);
		applePic = Toolkit.getDefaultToolkit().getImage("apple.png"); //load the picture
		evil = new apple(750, 400);
	}

	//the guys hit eachother

	public void crashing() {
			if (thanks.hitbox.intersects(claus.hitbox) && thanks.iscrashingSanta == false )
			{
				System.out.println("crash");
//			astro.dy = astro.dy +5;
//			astro.height = astro.height + 1;
//			astro.width = astro.width + 1;
				thanks.iscrashingSanta = true;
				System.out.println(thanks.iscrashingSanta);
				thanks.dx = -thanks.dx;
				claus.dx = -claus.dx;
				thanks.dy = -thanks.dy;
				claus.dy = -claus.dy;


			}
	//keeps track of when not crashing
		if (!thanks.hitbox.intersects(claus.hitbox)) {
			thanks.iscrashingSanta = false;
			//System.out.println("True");

		}

		if (thanks.hitbox.intersects(jack.hitbox) && thanks.iscrashingPumpkin == false ){
			thanks.iscrashingPumpkin = true;
			System.out.println(thanks.iscrashingPumpkin);
			thanks.dx = -thanks.dx;
			jack.dx = -jack.dx;
			thanks.dy = -thanks.dy;
			jack.dy = -jack.dy;
		}
		if (!thanks.hitbox.intersects(jack.hitbox)) {
			thanks.iscrashingPumpkin = false;
			//System.out.println("True");
		}

		if (claus.hitbox.intersects(jack.hitbox) && claus.iscrashingPumpkin == false ){
			thanks.iscrashingPumpkin = true;
			System.out.println(thanks.iscrashingPumpkin);
			claus.dx = -claus.dx;
			jack.dx = -jack.dx;
			claus.dy = -claus.dy;
			jack.dy = -jack.dy;
		}
		if (!thanks.hitbox.intersects(jack.hitbox)) {
			thanks.iscrashingPumpkin = false;
			//System.out.println("True");
		}

		//eating la comida
		//Pilgrim eats su comida
		if (thanks.hitbox.intersects(log.hitbox) && thanks.iscrashingYuleLog == false ) {
			System.out.println("crash");
			thanks.height = thanks.height + 4;
			thanks.width = thanks.width + 2;
			thanks.iscrashingSanta = true;

			if (!thanks.hitbox.intersects(log.hitbox))
				thanks.iscrashingYuleLog = false;
				//System.out.println("True");

		}


		}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings()
	{
      //calls the move( ) code in the objects
		claus.move();
		thanks.move();
		jack.move();
		crashing();

	}
	
   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);


		//background
		g.drawImage(winterPic, 0, 0, WIDTH, HEIGHT, null);
		//foods
		g.drawImage(cakePic, log.xpos, log.ypos, log.width, log.height, null);
		g.drawImage(turkeyPic, dinner.xpos, dinner.ypos, dinner.width, dinner.height, null);
		g.drawImage(candyPic, corn.xpos, corn.ypos, corn.width, corn.height, null);
		//draw the image of the astronaut
		g.drawImage(santaPic, claus.xpos, claus.ypos, claus.width, claus.height, null);
		g.drawImage(pilgrimPic, thanks.xpos, thanks.ypos, thanks.width, thanks.height, null);
		g.drawImage(scaryPic, jack.xpos, jack.ypos, jack.width, jack.height, null);
		g.drawImage(applePic, evil.xpos, evil.ypos, evil.width, evil.height, null);



		g.dispose();

		bufferStrategy.show();
	}
}