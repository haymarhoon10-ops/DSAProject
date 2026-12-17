/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package campussystem;

import campussystem.service.DataLoader;
import campussystem.ui.MainMenu;

/**
 * Entry point for the Smart Campus Navigation and Resource Management system.
 * It loads the campus data and starts the console menu.
 *
 * @author Durra
 */
public class CampusSystem {

    public static void main(String[] args) {
        DataLoader data = new DataLoader();
        new MainMenu(data).start();
    }
}
