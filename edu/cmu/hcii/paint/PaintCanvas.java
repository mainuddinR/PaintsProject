package edu.cmu.hcii.paint;
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class PaintCanvas extends JPanel {

    Vector history;
    
    Vector paintObjects;

    private final int initialWidth;
    private final int initialHeight;

    private PaintObject temporaryObject;
    private PaintObject hoveringObject;
    
    public PaintCanvas(int initialWidth, int initialHeight) {
        
        this.initialWidth = initialWidth;
        this.initialHeight = initialHeight;
        setPreferredSize(new Dimension(initialWidth, initialHeight));
        setBackground(Color.white);

        paintObjects = new Vector();
        
        history = new Vector();
        
    }
    
    public void paintComponent(Graphics g) {

		super.paintComponent(g);

		((Graphics2D) g).addRenderingHints(
			new java.awt.RenderingHints(
				java.awt.RenderingHints.KEY_ANTIALIASING,
				java.awt.RenderingHints.VALUE_ANTIALIAS_ON));
        
        Iterator paintObjectIterator = paintObjects.iterator();
        while(paintObjectIterator.hasNext())
			try {
		        ((PaintObject)paintObjectIterator.next()).paint((Graphics2D)g); 
			} catch(Exception e) { 
				System.err.println("The graphics context isn't a Graphics2D. No anti-aliasing!");
			}
        
        if(temporaryObject != null) temporaryObject.paint((Graphics2D)g);
        
		if(hoveringObject != null) {
			
			Rectangle rect = hoveringObject.getBoundingBox();
			g.setColor(Color.black);
			g.drawRect((int)rect.getX() - 1, (int)rect.getY() - 1, (int)rect.getWidth() + 2, (int)rect.getHeight() + 2);
			hoveringObject.paint((Graphics2D)g);
			
		}
        
    }
    
    public int sizeOfHistory() { return history.size(); }
    
    public void setTemporaryObject(PaintObject temporaryObject) {
        
        this.temporaryObject = temporaryObject;
    updatePreferredSize();
        repaint();
        
    }
    
    public void setHoveringObject(PaintObject hoveringObject) {
    	
    	this.hoveringObject = hoveringObject;
    updatePreferredSize();
    	repaint();
    	
    }
    
    public void addPaintObject(PaintObject newObject) {
        
        history.addElement(new Vector(paintObjects));
        paintObjects.addElement(newObject);
    updatePreferredSize();
        repaint();
        
    }
    
    public void clear() {
        
        history.addElement(new Vector(paintObjects));
        paintObjects.removeAllElements();
    updatePreferredSize();
        repaint();

    }

    public void undo() { 
        
  if(history.isEmpty()) return;

  int lastIndex = history.size() - 1;
  paintObjects = (Vector) history.elementAt(lastIndex);
  history.removeElementAt(lastIndex);
  updatePreferredSize();
  repaint();

    }

  private void updatePreferredSize() {
    int preferredWidth = initialWidth;
    int preferredHeight = initialHeight;

    preferredWidth = Math.max(preferredWidth, maxExtent(temporaryObject, true));
    preferredHeight = Math.max(preferredHeight, maxExtent(temporaryObject, false));
    preferredWidth = Math.max(preferredWidth, maxExtent(hoveringObject, true));
    preferredHeight = Math.max(preferredHeight, maxExtent(hoveringObject, false));

    Iterator paintObjectIterator = paintObjects.iterator();
    while(paintObjectIterator.hasNext()) {
      PaintObject paintObject = (PaintObject) paintObjectIterator.next();
      preferredWidth = Math.max(preferredWidth, maxExtent(paintObject, true));
      preferredHeight = Math.max(preferredHeight, maxExtent(paintObject, false));
    }

    Dimension currentPreferredSize = getPreferredSize();
    if(currentPreferredSize == null || currentPreferredSize.width != preferredWidth || currentPreferredSize.height != preferredHeight) {
      setPreferredSize(new Dimension(preferredWidth, preferredHeight));
      revalidate();
    }
  }

  private int maxExtent(PaintObject paintObject, boolean width) {
    if(paintObject == null) return 0;
    Rectangle bounds = paintObject.getBoundingBox();
    if(bounds == null) return 0;
    return width ? (int) bounds.getMaxX() + 1 : (int) bounds.getMaxY() + 1;
  }


}
