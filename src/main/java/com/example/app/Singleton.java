package com.example.app;

/**
 * Thread-safe lazy singleton that can be replaced on refresh.
 *
 * {@link #getInstance()} returns the current object. {@link #refresh()} stores
 * a new object; later calls return that object until the next refresh.
 */
public final class Singleton {
  private static volatile Singleton instance;

  private final String id;

  private Singleton() {
    this.id = "singleton-" + System.identityHashCode(this);
  }

  public static Singleton getInstance() {
    Singleton current = instance;
    if (current == null) {
      synchronized (Singleton.class) {
        current = instance;
        if (current == null) {
          current = new Singleton();
          instance = current;
        }
      }
    }
    return current;
  }

  public static synchronized Singleton refresh() {
    Singleton created = new Singleton();
    instance = created;
    return created;
  }

  public String getId() {
    return id;
  }
}
