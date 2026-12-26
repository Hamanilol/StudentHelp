package com.smartcampus;

import com.smartcampus.service.BookingService;
import com.smartcampus.service.CourseSchedulerService;
import com.smartcampus.service.NavigationService;
import com.smartcampus.service.ResourceService;
import com.smartcampus.service.SearchSortService;
import com.smartcampus.ui.BookingMenu;
import com.smartcampus.ui.MainMenu;
import com.smartcampus.ui.NavigationMenu;
import com.smartcampus.ui.ResourceMenu;
import com.smartcampus.ui.SchedulerMenu;
import com.smartcampus.ui.SearchSortMenu;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Application entry point.
 *
 * <p><b>Design decision:</b> {@code Main} contains no logic. It creates the services, loads the
 * sample data, hands everything to the menus and starts the main menu. One shared reader is
 * created here and given to every menu. Keeping {@code Main} this thin means the UI can later be
 * swapped (e.g. for JavaFX) without touching any service code.</p>
 *
 * <p><b>Order matters:</b> {@code ResourceService} is created before {@code BookingService} and
 * {@code SearchSortService}, because both receive it through their constructors.</p>
 *
 * <p><b>Owner:</b> Member 1 (wiring); every member registers their own service here.</p>
 */
public class Main {

    public static void main(String[] args) {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        NavigationService navigationService = new NavigationService();
        ResourceService resourceService = new ResourceService();
        BookingService bookingService = new BookingService(resourceService);
        CourseSchedulerService schedulerService = new CourseSchedulerService();
        SearchSortService searchSortService = new SearchSortService(resourceService);

        navigationService.loadSampleMap();
        resourceService.loadSampleResources();
        schedulerService.loadSampleCourses();

        MainMenu mainMenu = new MainMenu(
                new NavigationMenu(navigationService, input),
                new ResourceMenu(resourceService, input),
                new BookingMenu(bookingService, input),
                new SchedulerMenu(schedulerService, input),
                new SearchSortMenu(searchSortService, input),
                input);
        mainMenu.run();
    }
}