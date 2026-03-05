package ca.utoronto.utm.assignment2.paint;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * The View class manages the user interface for the paint application,
 * including the menu bar, canvas, shape chooser, and color chooser panels.
 * It handles user interactions and delegates actions to the appropriate components.
 */
public class View implements EventHandler<ActionEvent> {
    private PaintModel paintModel;
    private PaintPanel paintPanel;
    private ShapeChooserPanel shapeChooserPanel;
    private ColorChooserPanel colorChooserPanel;
    private ThicknessChooserPanel thicknessChooserPanel;
    private CheckMenuItem solid, outline;
    private Scene scene;
    private ImageView imageView;
    private BorderPane root;
    private StackPane centreStack;
    private VBox rightBox;

    /**
     * Creates a new View and initializes the user interface
     * @param model the PaintModel to observe and update
     * @param stage the primary Stage for displaying the application
     */
    public View(PaintModel model, Stage stage) {
        this.paintModel = model;

        this.paintPanel = new PaintPanel(this.paintModel);
        this.shapeChooserPanel = new ShapeChooserPanel(this);
        this.colorChooserPanel = new ColorChooserPanel(this);
        this.thicknessChooserPanel = new ThicknessChooserPanel(this);

        root = new BorderPane();

        rightBox = new VBox(10);
        rightBox.getChildren().addAll(this.colorChooserPanel, this.thicknessChooserPanel);
        root.setTop(createMenuBar());

        imageView = new ImageView();
        this.imageView.setPreserveRatio(false);

        root.setRight(rightBox);
        root.setCenter(this.paintPanel);
        root.setLeft(this.shapeChooserPanel);

        centreStack = new StackPane();

        centreStack.getChildren().addAll(imageView, this.paintPanel);
        this.imageView.fitWidthProperty().bind(centreStack.widthProperty());
        this.imageView.fitHeightProperty().bind(centreStack.heightProperty());

        root.setCenter(centreStack);
        scene = new Scene(root);

        stage.setScene(scene);

        stage.setTitle("Paint");
        stage.show();
    }

    /**
     * Gets the PaintModel associated with this view
     * @return the PaintModel
     */
    public PaintModel getPaintModel() {
        return this.paintModel;
    }

    /**
     * Sets the current drawing mode and exits selection mode
     * @param name the name of the shape to create (e.g., "Circle", "Rectangle")
     */
    public void setMode(String name){
        ShapeCreation shape = ShapeCreationMap.create(name);
        this.paintPanel.setMode(shape);
        this.paintPanel.setSelectionMode(false);

    }

    /**
     * Sets the desired fill style
     * @param style desired fill style
     */
    public void setFillStyle(String style) {
        this.paintModel.setCurrentFillStyle(style);
    }

    /**
     * Updates the current thickness level and forwards it to both paint and the model.
     *
     * @param level the thickness level selected
     */
    public void setThickness(double level) {
        this.paintPanel.setThickness(level);
        this.paintModel.setThickness(level);
    }

    /**
     * Creates and configures the menu bar with File, Edit, and Fill Style menus
     * @return the configured MenuBar
     */
    private MenuBar createMenuBar() {

        MenuBar menuBar = new MenuBar();
        Menu menu;
        MenuItem menuItem;
        // A menu for File

        menu = new Menu("File");

        menuItem = new MenuItem("New");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Open");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Save");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menu.getItems().add(new SeparatorMenuItem());

        menuItem = new MenuItem("Exit");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuBar.getMenus().add(menu);

        // Another menu for Edit

        menu = new Menu("Edit");

        menuItem = new MenuItem("Cut");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Copy");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Paste");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Select");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menu.getItems().add(new SeparatorMenuItem());
        menuItem = new MenuItem("Undo");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Redo");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuBar.getMenus().add(menu);

        // Another menu for fill style
        menu = new Menu("Fill Style");

        this.solid = new CheckMenuItem("Solid");
        this.solid.setOnAction(this);
        menu.getItems().add(this.solid);

        this.outline = new CheckMenuItem("Outline");
        this.outline.setOnAction(this);
        menu.getItems().add(this.outline);

        this.solid.setSelected(true); // default selection

        menuBar.getMenus().add(menu);

        return menuBar;
    }

    /**
     * Handles menu item action events and delegates to appropriate methods
     * @param event the ActionEvent triggered by a menu item selection
     */
    @Override
    public void handle(ActionEvent event) {
        String command = ((MenuItem) event.getSource()).getText();
        System.out.println(command);
        if (command.equals("Exit")) {
            Platform.exit();
        } else if (command.equals("Solid") || command.equals("Outline")) {
            setFillStyle(command);
            if (command.equals("Solid")) { // ensures only one fill style is selected at a time
                this.outline.setSelected(false);
                this.solid.setSelected(true);
            } else {
                this.solid.setSelected(false);
                this.outline.setSelected(true);
            }
        } else if (command.equals("Undo")) {
            paintModel.undo();

        } else if (command.equals("Redo")) {
            paintModel.redo();
        } else if (command.equals("New")) {
            // Clears canvas and model
            GraphicsContext g2d = paintPanel.getGraphicsContext2D();
            g2d.clearRect(0, 0, paintPanel.getWidth(), paintPanel.getHeight());
            paintModel.clear();

            centreStack.getChildren().remove(imageView);

        } else if (command.equals("Open")) {

            FileChooser.ExtensionFilter exc1 = new FileChooser.ExtensionFilter("Images","*.png", "*.jpg", "*.gif", "*.jpeg");
            FileChooser fileChooser = new FileChooser();

            fileChooser.getExtensionFilters().add(exc1);
            File selectedFile = fileChooser.showOpenDialog(scene.getWindow());
            fileChooser.setInitialDirectory(new File("C:/Users/YourUsername/Downloads"));
            if (selectedFile != null) {
                Image image = new Image(selectedFile.toURI().toString());
                System.out.println("Open File" + selectedFile.getPath());
                imageView.setImage(image);
            }
        } else if (command.equals("Redo")) {
            paintModel.redo();
        } else if (command.equals("Copy")) {
            paintModel.copy();
        } else if (command.equals("Paste")) {
            paintModel.paste();
        } else if (command.equals("Cut")) {
            paintModel.cut();
        } else if (command.equals("Select")) {
            paintPanel.setSelectionMode(true);
        }
    }

}
