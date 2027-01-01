package baritone.api;

// Compile-only declaration. Not included in the recovered library.
public interface IBaritone {
    baritone.api.behavior.IPathingBehavior getPathingBehavior();
    baritone.api.process.ICustomGoalProcess getCustomGoalProcess();
    baritone.api.process.IMineProcess getMineProcess();
    baritone.api.pathing.calc.IPathingControlManager getPathingControlManager();
}
