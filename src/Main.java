import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    static boolean gameToggle = false;
    static int playerAmount;
    static int cards = 8;
    static int deckIndex;
    static int currentDeckSize;
    static String[][] gameMatrix;
    // Creating the deck
    static String[] deck = {
            // Red
            "1R", "1R", "3R", "3R", "4R", "4R", "5R", "5R", "6R", "6R", "7R", "7R", "8R", "8R", "9R", "9R",
            "2R", "2R", "SR", "SR", "RR", "RR", "TR", "TR", "+R", "+R",
            // Blue
            "1B", "1B", "3B", "3B", "4B", "4B", "5B", "5B", "6B", "6B", "7B", "7B", "8B", "8B", "9B", "9B",
            "2B", "2B", "SB", "SB", "RB", "RB", "TB", "TB", "+B", "+B",
            // Green
            "1G", "1G", "3G", "3G", "4G", "4G", "5G", "5G", "6G", "6G", "7G", "7G", "8G", "8G", "9G", "9G",
            "2G", "2G", "SG", "SG", "RG", "RG", "TG", "TG", "+G", "+G",
            // Yellow
            "1Y", "1Y", "3Y", "3Y", "4Y", "4Y", "5Y", "5Y", "6Y", "6Y", "7Y", "7Y", "8Y", "8Y", "9Y", "9Y",
            "2Y", "2Y", "SY", "SY", "RY", "RY", "TY", "TY", "+Y", "+Y",
            // Special
            "CC", "CC", "CC", "CC",
            "WT", "WT"
    };
    static String[] discardPile = new String[deck.length + 1];
    static int lastPlayedCardIndex = 0;
    static int amountOfPlusTwo = 0;
    static int playerTurn = 0;
    static int gameDirection = 1;
    static String colorChangeGlobal;
    static boolean takiOpen = false;

    public static void gameToggle() {
        currentDeckSize = deck.length;
        asking_for_players();
        shufflingTheDeck();
        dealing();
        discardPileStart();
    }
    public static int scannerToInt(){
        int Int;
        while(true) {
            String string = sc.next();
            try {
                Int = Integer.parseInt(string.trim());
                break;
            }
            catch (NumberFormatException e){
                System.out.println("Invalid input, please enter a number:");
            }
        }
        return Int;
    }

    public static void clearScreen() {
        int i = 0;
        while(i <= 39){
          System.out.println("\n ");
          i++;
        }
    }

    public static void waitForInput(int scenario) {
        String sop = "Press Enter when you're ready to see your hand...";
        if (scenario == 2){
            sop = "Press Enter to end your turn...";
        }
        System.out.print(sop);
        sc.nextLine();
        return;
    }
    public static void asking_for_players() {
        // Checking player amount
        System.out.println("How many players are there? (2+ players needed)");
        playerAmount = scannerToInt();

        // player amount limiter
        while (playerAmount < 2 || playerAmount > 10) {
            System.out.println("Invalid player amount. Enter a number between 2 and 10...");
            playerAmount = scannerToInt();
        }

        gameMatrix = new String[deck.length][playerAmount];
        sc.nextLine();
    }

    public static void shufflingTheDeck() {
        // Shuffling the deck
        System.out.println("shuffling the deck...");

        for (int i = currentDeckSize - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            String temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }
    }

    public static void dealing() {
        // Dealing
        deckIndex = 0;
        for (int i = 0; i < playerAmount; i++) {
            for (int j = 0; j < cards; j++) {
                gameMatrix[j][i] = deck[deckIndex];
                deck[deckIndex] = "00";
                deckIndex++;
            }
        }
    }

    public static void discardPileStart() {
        // Starting the Discard pile
        int stop = 0;
        int i = 0;
        while (stop != 1) {
            discardPile[i] = deck[deckIndex];
            deck[deckIndex] = "00";
            deckIndex++;
            if (discardPile[i].charAt(0) == '1' || discardPile[i].charAt(0) == '3' || discardPile[i].charAt(0) == '4' ||
                    discardPile[i].charAt(0) == '5' || discardPile[i].charAt(0) == '6' || discardPile[i].charAt(0) == '7' ||
                    discardPile[i].charAt(0) == '8' || discardPile[i].charAt(0) == '9') {
                stop = 1;
                lastPlayedCardIndex = i;
            } else {
                i++;
            }
        }

        gameToggle = true;
    }

    // Changing last played card
    public static void lastPlayedCard(String lastPlayedCard) {
        lastPlayedCardIndex++;
        if (lastPlayedCard.equals("CC")) {
            discardPile[lastPlayedCardIndex] = colorChangeGlobal;
        } else {
            discardPile[lastPlayedCardIndex] = lastPlayedCard;
        }
    }

    public static int addCard(int player, int amountToDraw) {
        int drawn = 0;
        // Drawing card/s
        for (int j = 0; j < amountToDraw; j++) {
            // Checking card availability in deck
            if (deckIndex >= currentDeckSize) {
                System.out.println("The deck is empty...");

                String topCard = discardPile[lastPlayedCardIndex];
                int newDeckCount = 0;

                // Copying all cards before the top card back to the deck
                for (int idxDiscard = 0; idxDiscard < lastPlayedCardIndex; idxDiscard++) {
                    if (discardPile[idxDiscard] != null) {
                        String card = discardPile[idxDiscard];
                        if (card.charAt(0) == 'W') {
                            card = "WT";
                        } else if (card.charAt(0) == 'C') {
                            card = "CC";
                        }
                        deck[newDeckCount] = card;
                        discardPile[idxDiscard] = null;
                        newDeckCount++;
                    }
                }

                // Keeping the top card on the discard pile
                discardPile[lastPlayedCardIndex] = null;
                discardPile[0] = topCard;
                lastPlayedCardIndex = 0;

                if (newDeckCount == 0) {
                    System.out.println("\nNo card left to draw, press 'q' to quit or 'p' to play");
                    return drawn;
                }

                currentDeckSize = newDeckCount;
                deckIndex = 0;
                shufflingTheDeck();
            }

            for (int i = 0; i < gameMatrix.length; i++) {
                if (gameMatrix[i][player] == null) {
                    gameMatrix[i][player] = deck[deckIndex];
                    deck[deckIndex] = "00";
                    deckIndex++;
                    drawn++;
                    System.out.println("\nPlayer " + (player + 1) + " drew card " + (j + 1) + "/" + amountToDraw + ": " + gameMatrix[i][player]);
                    break;
                }
            }
        }
        return drawn;
    }

    // Checking player hand size
    static int playerDeckLength;

    public static void chackingCard(int currentPlayer) {
        playerDeckLength = 0;
        for (String[] matrix : gameMatrix) {
            if (matrix[currentPlayer] != null) {
                playerDeckLength++;
            }
        }
    }

    public static void printPlayerHand(int currentPlayer) {
        for (int i = 0; i < deck.length; i++) {
            if (gameMatrix[i][currentPlayer] != null) {
                System.out.println("card " + (i + 1) + ": " + gameMatrix[i][currentPlayer]);
            }
        }
    }

    public static void removeCardFromHand(int currentPlayer, int cardPlayed) {
        chackingCard(currentPlayer);
        gameMatrix[cardPlayed - 1][currentPlayer] = null;
        for (int i = cardPlayed; i < playerDeckLength; i++) {
            gameMatrix[i - 1][currentPlayer] = gameMatrix[i][currentPlayer];
        }
        gameMatrix[playerDeckLength - 1][currentPlayer] = null;
    }

    // Checking if the chosen card can be played
    public static boolean playCard(String cardToPlay, int currentPlayer) {
        if (amountOfPlusTwo > 0 && cardToPlay.charAt(0) != '2') {
            return false;
        }

        char topValue = discardPile[lastPlayedCardIndex].charAt(0);
        char topColor = discardPile[lastPlayedCardIndex].charAt(1);
        boolean sameColorOrValue = cardToPlay.charAt(1) == topColor || cardToPlay.charAt(0) == topValue;

        switch (cardToPlay.charAt(0)) {
            // Normal cards
            case '1', '3', '4', '5', '6', '7', '8', '9':
                if (sameColorOrValue) {
                    System.out.println("\nYou played: " + cardToPlay);
                    return true;
                }
                break;

            // Special cards
            case '2': // +2
                if (sameColorOrValue) {
                    int nextPlayer = (((currentPlayer + gameDirection) % playerAmount) + playerAmount) % playerAmount;
                    amountOfPlusTwo++;
                    System.out.println("\nYou played +2, player " + (nextPlayer + 1) + " has to take " + (amountOfPlusTwo * 2) + " cards: " + cardToPlay);
                    return true;
                }
                break;

            case 'S': // stop
                if (sameColorOrValue) {
                    int nextPlayer = (((currentPlayer + gameDirection) % playerAmount) + playerAmount) % playerAmount;
                    System.out.println("\nYou Stopped the next player " + (nextPlayer + 1) + ": " + cardToPlay);
                    playerTurn += gameDirection;
                    return true;
                }
                break;

            case 'R': // reverse
                if (sameColorOrValue) {
                    playedReverse(cardToPlay);
                    return true;
                }
                break;

            case 'T': // taki
                if (sameColorOrValue || topValue == 'W') {
                    System.out.println("\nYou played taki: " + cardToPlay);
                    return true;
                }
                break;

            case '+': // plus
                if (sameColorOrValue) {
                    System.out.println("\nYou played: " + cardToPlay);
                    playerTurn -= gameDirection;
                    return true;
                }
                break;

            case 'C': // color change
                System.out.println("\nYou played color change: " + cardToPlay);
                return true;

            case 'W': // wild taki
                System.out.println("\nYou played wild taki: " + cardToPlay);
                return true;

            default:
                break;
        }
        return false;
    }

    public static void colorChange(){
        if (playerDeckLength > 1) {
            System.out.println("What color do you wanna change to? (Red, Green, Blue or Yellow)");
            char colorChange = Character.toUpperCase(sc.next().charAt(0));

            while (colorChange != 'R' && colorChange != 'G' && colorChange != 'B' && colorChange != 'Y') {
                System.out.println("Color not valid");
                colorChange = Character.toUpperCase(sc.next().charAt(0));
            }
            colorChangeGlobal = "C" + colorChange;
        }
    }

    public static void playedReverse(String lastCard){
        if(playerAmount == 2) {
            playerTurn -= gameDirection;
            System.out.println("\nyou played: " + lastCard + ", You have another turn!");
        }
        else{
            if (gameDirection == 1) {
                gameDirection = -1;
                System.out.println("you played: " + lastCard + ", the game direction is in reverse!");
            } else {
                System.out.println("you played: " + lastCard + ", the game direction is back to normal!");
                gameDirection = 1;
            }
        }
    }

    // Playing TAKI
    public static void playTaki(int currentPlayer, char takiColor) {
        if (playerDeckLength > 1) {
            System.out.println("\n--- TAKI OPEN! Active color: " + takiColor + " ---");
        takiOpen = true;
        String lastCardInTaki = null;

        while (true) {
            System.out.println("\nTop card: " + discardPile[lastPlayedCardIndex]);
            printPlayerHand(currentPlayer);

            chackingCard(currentPlayer);
            if (playerDeckLength == 0) {
                System.out.println("No cards left in hand - closing TAKI.");
                break;
            }

            System.out.println("Choose a card of color '" + takiColor + "' to play (or 0 to close TAKI):");
            int cardPlayed = scannerToInt();

            if (cardPlayed == 0) {
                System.out.println("TAKI closed.");
                takiOpen = false;
                break;
            }

            if (cardPlayed < 1 || cardPlayed > playerDeckLength) {
                System.out.println("Invalid card number, try again.");
                continue;
            }

            String chosenCard = gameMatrix[cardPlayed - 1][currentPlayer];
            if (chosenCard.charAt(1) != takiColor && chosenCard.charAt(0) != 'W' && chosenCard.charAt(0) != 'C') {
                System.out.println("During TAKI you can only play cards of color '" + takiColor + "' or special cards (WT, CC)");
                continue;
            }

            String cardForDiscard;
            boolean closeTaki = false;

            if (chosenCard.charAt(0) == 'W') {
                cardForDiscard = "W" + takiColor;
            }

            else if (chosenCard.charAt(0) == 'C') {
                System.out.println("\nPress 'p' to change color (closes TAKI) or 'a' to dump CC and keep playing TAKI:");

                char tempPress = Character.toLowerCase(sc.next().charAt(0));

                while (tempPress != 'p' && tempPress != 'a') {
                    System.out.println("Invalid input, press 'p' or 'a':");
                    tempPress = Character.toLowerCase(sc.next().charAt(0));
                }

                if (tempPress == 'p') {
                    colorChange();
                    closeTaki = true;
                }
                else {
                    colorChangeGlobal = "C" + takiColor;
                }
                cardForDiscard = chosenCard;
            }
            else {
                cardForDiscard = chosenCard;
            }

            System.out.println("\nYou played: " + chosenCard);
            lastPlayedCard(cardForDiscard);
            removeCardFromHand(currentPlayer, cardPlayed);
            lastCardInTaki = cardForDiscard;

            if (closeTaki) {
                takiOpen = false;
                break;
            }
        }

        // Apply special effect if the closing card of the TAKI was 2+, +, S or R
        if (lastCardInTaki != null) {
            int nextPlayer = (((currentPlayer + gameDirection) % playerAmount) + playerAmount) % playerAmount;
            if (lastCardInTaki.charAt(0) == '2') {
                amountOfPlusTwo++;
                System.out.println("\nYou played +2, player " + (nextPlayer + 1) + " has to take " + (amountOfPlusTwo * 2)  + " cards: " + lastCardInTaki + "!");
            }
            else if (lastCardInTaki.charAt(0) == '+') {
                playerTurn -= gameDirection;
                System.out.println("\nyou played: " + lastCardInTaki + ", You have another turn!");
            }
            else if (lastCardInTaki.charAt(0) == 'S') {
                playerTurn += gameDirection;
                System.out.println("\nyou played: " + lastCardInTaki + " on player " + (nextPlayer + 1) + "!");

            }

            else if (lastCardInTaki.charAt(0) == 'R') {
                playedReverse(lastCardInTaki);
            }
        }
        }
    }

    public static void main(String[] args) {
        gameToggle();
        int lastPlayer = -1;

        while (gameToggle) {
            // Discard pile display
            System.out.println("\n --- Discard Pile ---");
            {
                int temp = 0;
                for (int i = discardPile.length - 1; i >= 0; i--) {
                    if (discardPile[i] != null && temp != 3) {
                        System.out.println("card " + (temp + 1) + ": " + discardPile[i]);
                        temp++;
                    }
                }
            }

            // Calculating turns
            int currentPlayer = ((playerTurn % playerAmount) + playerAmount) % playerAmount;
            int nextPlayer = (((currentPlayer + gameDirection) % playerAmount) + playerAmount) % playerAmount;

            //game direction
            System.out.println("\nThe next player is player: " + (nextPlayer + 1));


            //Printing how much card are left fot all the other players
            for(int i = 0; i < playerAmount; i++){
                chackingCard(i);
                if(currentPlayer != i){
                    System.out.println("player " + (i + 1) + " has " + playerDeckLength + " cards left");
                }
                else {
                    System.out.println("You (player " + (i + 1) + ") have " + playerDeckLength + " cards left");
                }
            }

            System.out.println("\n --- Player " + (currentPlayer + 1) + " turn ---");

            // Printing player's hand
            boolean turnDone = false;
            if (lastPlayer != currentPlayer) {
                waitForInput(1);
            }
            printPlayerHand(currentPlayer);
            lastPlayer = currentPlayer;
            while(!turnDone && gameToggle){

                // Checking what the player wants to do
                boolean playedPlus2Before = amountOfPlusTwo > 0;

                if (playedPlus2Before) {
                    System.out.println("\nThe person before you placed a +2 card. press 'p' to play or press 'a' to take " + amountOfPlusTwo * 2 + " cards");
                } else {
                    System.out.println("\ntype 'p' to play a card or type 'a' to take a card (type 'q' to quit)");
                }

                switch (Character.toLowerCase(sc.next().charAt(0))) {
                    case 'a':
                        int drawn;
                        if (playedPlus2Before) {
                            drawn = addCard(currentPlayer, amountOfPlusTwo * 2);
                            amountOfPlusTwo = 0;
                            if (drawn == 0) {
                                System.out.println("The +2 penalty was canceled because no cards are left to draw. Play a card!");
                            }
                        }
                        else {
                            drawn = addCard(currentPlayer, 1);
                        }

                        if (drawn > 0) {
                            playerTurn += gameDirection;
                            turnDone = true;
                            sc.nextLine();
                            waitForInput(2);
                            clearScreen();
                        }
                        break;

                    case 'p':
                        System.out.println("\nWhich card do you want to play? (the number of the card, or 0 to go back)");

                        int cardPlayed = scannerToInt();
                        chackingCard(currentPlayer);

                        while (cardPlayed != 0 && (cardPlayed < 1 || playerDeckLength < cardPlayed || !playCard(gameMatrix[cardPlayed - 1][currentPlayer], currentPlayer))) {
                            if (amountOfPlusTwo > 0) {
                                System.out.println("\nYou can only play +2 (or 0 to go back and draw cards)");
                            }
                            else {
                                System.out.println("\nInvalid card, please select another card (or 0 to go back)");
                            }
                            cardPlayed = scannerToInt();
                            chackingCard(currentPlayer);
                        }
                        if (cardPlayed == 0){
                            System.out.println("\n --- Back to player " + (currentPlayer + 1) +  "'s deck --- ");
                            printPlayerHand(currentPlayer);
                            break;
                        }

                        String nameOfCardPlayed = gameMatrix[cardPlayed - 1][currentPlayer];
                        char previousColor = discardPile[lastPlayedCardIndex].charAt(1);

                        // Deleting the played card from the player's hand first
                        removeCardFromHand(currentPlayer, cardPlayed);

                        if (nameOfCardPlayed.charAt(0) == 'C') {
                            colorChange();
                        }
                        if (nameOfCardPlayed.charAt(0) == 'T') {
                            lastPlayedCard(nameOfCardPlayed);
                            playTaki(currentPlayer, nameOfCardPlayed.charAt(1));
                        } else if (nameOfCardPlayed.charAt(0) == 'W') {
                            lastPlayedCard("W" + previousColor);
                            playTaki(currentPlayer, previousColor);
                        } else {
                            lastPlayedCard(nameOfCardPlayed);
                        }

                        chackingCard(currentPlayer);
                        if (playerDeckLength == 0 && discardPile[lastPlayedCardIndex].charAt(0) != '+') {
                            System.out.println("\nPlayer " + (currentPlayer + 1) + " Won!!!");
                            gameToggle = false;
                            break;
                        }

                        sc.nextLine();
                        waitForInput(2);
                        clearScreen();
                        playerTurn += gameDirection;
                        turnDone = true;
                        break;

                    case 'q':
                        gameToggle = false;
                        break;

                    default:
                        System.out.println("invalid input");
                }
            }
        }
    }
}
