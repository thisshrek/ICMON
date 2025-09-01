# ICMON

ICMON is a project aimed to recreate Pokémon Emerald in Java. This project involves replicating core functionalities of the original game, including battle mechanics, exploration, and interaction with various game elements.

## Play

You can Download and play the game [Here](https://thatshrek.itch.io/icmon).

## Features

- Battle System
- Exploration and Map Navigation
- Interaction with NPCs and Game Objects

## Screenshots
<div style="display: flex; justify-content: space-around;">
 <img src="./icmon/src/main/resources/screenshots/screenshot1.JPG" width="30%"/> 
 <img src="./icmon/src/main/resources/screenshots/screenshot2.JPG" width="30%"/> 
 <img src="./icmon/src/main/resources/screenshots/screenshot3.JPG" width="30%"/> 
</div>

## ICMon Game Description

To launch the game, simply run the `Play.java` class located in the path `src/main/java/cocoman.games.icmon`.

**Controls**
- Arrow keys / ZQSD / WASD: Move / navigate menus
- L / F: Interact / Collect Pokéball
- R: Open pause menu
- Space: Scroll through dialogue / introduction and battle conclusion
- Enter / E: Choose an attack during battle

## ICMon Game Scenario
- The game begins with an introduction (Introduction Event), which is a welcome message with the character spawning in the house. At this point, the character does not yet have any Pokémon in their collection.
- Then the first interaction event with Prof. Oak begins. The character must talk to Prof. Oak to receive their first Pokémon (the assistant will tell the player to go see Prof. Oak during this event).
- Next, the Pokéball Collection event begins. A Pokéball appears in the Town area, and it can be collected by pressing L/F. This Pokéball gives the player a new Pokémon (Bulbasaur).
- There is also a Bulbasaur in the arena that can be fought at any time during the game (as long as the player has at least one Pokémon in their collection; otherwise, a dialogue will appear saying it’s not possible).
- Finally, the player must defeat Garry, who is found in the House.

### Prerequisites

- Java Development Kit (JDK) 8 or higher

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/thisshrek/ICMON.git

3. Navigate to the project directory:
   ```bash
   cd ICMON

## Project Structure

 - icmon/src/main/java/cocoman/games: Contains the source code for the project
 - game-engine: Includes the game engine used for this project. This was developed by the cs107 team at EPFL.

## Contributing
Contributions are welcome! Please fork this repository and submit pull requests.

## License
This project is licensed under the MIT License - see the [LICENSE](https://github.com/thisshrek/ICMON?tab=MIT-1-ov-file) file for details.
