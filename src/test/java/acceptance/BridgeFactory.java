package acceptance;

final class BridgeFactory {
    private BridgeFactory() {}
    static ProjectBridge create() {
        String className = System.getProperty("bridge.class", "acceptance.ProjectBridgeStub");
        try {
            return Class.forName(className).asSubclass(ProjectBridge.class).getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create bridge: " + className, e);
        }
    }
}
