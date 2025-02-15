package de.uniks.pmws2425.yahtzee.model;
import java.beans.PropertyChangeSupport;

public class Dice
{
   public static final String PROPERTY_NUMBER = "number";
   public static final String PROPERTY_IS_SELECTED = "isSelected";
   public static final String PROPERTY_PLAYER = "player";
   private int number;
   private boolean isSelected;
   private Player player;
   protected PropertyChangeSupport listeners;

   public int getNumber()
   {
      return this.number;
   }

   public Dice setNumber(int value)
   {
      if (value == this.number)
      {
         return this;
      }

      final int oldValue = this.number;
      this.number = value;
      this.firePropertyChange(PROPERTY_NUMBER, oldValue, value);
      return this;
   }

   public boolean isIsSelected()
   {
      return this.isSelected;
   }

   public Dice setIsSelected(boolean value)
   {
      if (value == this.isSelected)
      {
         return this;
      }

      final boolean oldValue = this.isSelected;
      this.isSelected = value;
      this.firePropertyChange(PROPERTY_IS_SELECTED, oldValue, value);
      return this;
   }

   public Player getPlayer()
   {
      return this.player;
   }

   public Dice setPlayer(Player value)
   {
      if (this.player == value)
      {
         return this;
      }

      final Player oldValue = this.player;
      if (this.player != null)
      {
         this.player = null;
         oldValue.withoutDices(this);
      }
      this.player = value;
      if (value != null)
      {
         value.withDices(this);
      }
      this.firePropertyChange(PROPERTY_PLAYER, oldValue, value);
      return this;
   }

   public boolean firePropertyChange(String propertyName, Object oldValue, Object newValue)
   {
      if (this.listeners != null)
      {
         this.listeners.firePropertyChange(propertyName, oldValue, newValue);
         return true;
      }
      return false;
   }

   public PropertyChangeSupport listeners()
   {
      if (this.listeners == null)
      {
         this.listeners = new PropertyChangeSupport(this);
      }
      return this.listeners;
   }

   public void removeYou()
   {
      this.setPlayer(null);
   }
}
