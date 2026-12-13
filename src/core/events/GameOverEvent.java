package core.events;


public class GameOverEvent extends SimpleEvent<IGameOverListener, GameOverEventArgs>{

    @Override
    protected void fireAction(IGameOverListener listener, GameOverEventArgs eventArgs) {

        listener.gameOver(eventArgs);

    }
    
}
