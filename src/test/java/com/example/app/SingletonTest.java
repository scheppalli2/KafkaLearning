package com.example.app;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class SingletonTest {
  @Test
  void returnsTheSameInstance() {
    assertSame(Singleton.getInstance(), Singleton.getInstance());
  }

  @Test
  void refreshReplacesTheInstance() {
    Singleton first = Singleton.getInstance();
    Singleton created = Singleton.refresh();
    assertNotSame(first, created);
    assertSame(created, Singleton.getInstance());
  }
}
