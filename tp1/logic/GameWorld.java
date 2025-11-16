//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.Mario;


//permite a los objetos del juego interactuar con el entorno (comprobar solidez, agregar puntos, callbacks)
//es para interacciones y callbacks
public interface GameWorld {
	boolean isSolid(Position pos);					//comprueba si una posicion es solida
    void doInteractionsFrom(GameItem gameItem);			//maneja interacciones desde mario
    void addPoints(int i);							//agrega puntos al total
    void marioDies();								//callback cuando Mario muere
    void marioExited();								//callback cuando Mario llega a la puerta
	void setMario(Mario mario);						//instanciar a Mario
	void addPendingGameObject(GameObject go);		//agrega objetos creados durante el doInteractionsFrom(): mushroom
	void updateLives();
	int getLives();
}
