package edu.cmu.hcii.paint;
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class PaintCanvas extends JPanel {

    Vector history;
    
    Vector paintObjects;

    private PaintObject temporaryObject;
    private PaintObject hoveringObject;
    
    private void enlargeToFit(PaintObject object) {
    if(object == null) return;

    Rectangle bounds = object.getBoundingBox();
    Dimension currentSize = getPreferredSize();

    int newWidth = Math.max(currentSize.width, bounds.x + bounds.width + 10);
    int newHeight = Math.max(currentSize.height, bounds.y + bounds.height + 10);

    if(newWidth != currentSize.width || newHeight != currentSize.height) {
        setPreferredSize(new Dimension(newWidth, newHeight));
        revalidate();
    }
}

    public PaintCanvas(int initialWidth, int initialHeight) {
        
        setBackground(Color.white);
        setPreferredSize(new Dimension(initialWidth, initialHeight));
        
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
        enlargeToFit(temporaryObject);
        repaint();
        
    }
    
    public void setHoveringObject(PaintObject hoveringObject) {
    	
    	this.hoveringObject = hoveringObject;
    	repaint();
    	
    }
    
    public void addPaintObject(PaintObject newObject) {
        
        history.addElement(new Vector(paintObjects));
        paintObjects.addElement(newObject);
        enlargeToFit(newObject);
        repaint();
        
    }
    
    public void clear() {

        if(paintObjects.size() == 0) return;
        
        history.addElement(new Vector(paintObjects));
        paintObjects.removeAllElements();
        repaint();

    }

    public void undo() { 
        
        if(history.size() == 0) return;

        paintObjects = (Vector)history.lastElement();
        history.removeElement(history.lastElement());
        repaint();

    }


}
