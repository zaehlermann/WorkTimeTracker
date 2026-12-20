package de.zaehlermann.timetracker.base.ui.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.Main;
import com.vaadin.flow.component.html.UnorderedList;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;
import de.zaehlermann.timetracker.base.ui.component.ViewToolbar;
import de.zaehlermann.timetracker.i18n.MessageKeys;
import jakarta.annotation.security.PermitAll;

import java.io.Serial;

/**
 * This view shows up when a user navigates to the root ('/') of the application.
 */
@Route
@PermitAll // When security is enabled, allow all authenticated users
public final class MainView extends Main {

  @Serial
  private static final long serialVersionUID = -5009310100331747758L;

  MainView() {
    addClassName(LumoUtility.Padding.MEDIUM);
    add(new ViewToolbar(MessageKeys.MAIN.getTranslation()));

    final Card welcome = new Card();
    welcome.addThemeVariants(CardVariant.OUTLINED);
    welcome.setTitle(MessageKeys.MAIN_WELCOME_0.getTranslation());
    welcome.add(new Div(MessageKeys.MAIN_WELCOME_1.getTranslation()));
    welcome.add(new Div(MessageKeys.MAIN_WELCOME_2.getTranslation()));
    welcome.add(new Div(MessageKeys.MAIN_WELCOME_3.getTranslation()));
    welcome.add(new Div(MessageKeys.MAIN_WELCOME_4.getTranslation()));

    final UnorderedList v180 = new UnorderedList();
    v180.add(new ListItem("Versionshinweise eingeführt"));
    v180.add(new ListItem("Update Vaadin 25.3.5 -> 25.4.0"));
    v180.add(new ListItem("Update Spring Boot Parent 4.1.0 -> 4.2.0"));
    v180.add(new ListItem("Update Java 21 LTS -> 25 LTS"));

    final Card cardV180 = new Card();
    cardV180.addThemeVariants(CardVariant.OUTLINED);
    cardV180.setSubtitle("Time Tracker v.1.8.0");
    cardV180.add(v180);

    final Card changelog = new Card();
    changelog.addThemeVariants(CardVariant.OUTLINED);
    changelog.setTitle("Versionshinweise");
    changelog.add(cardV180);

    VerticalLayout verticalLayout = new VerticalLayout(welcome, changelog);
    add(verticalLayout);

  }

  /**
   * Navigates to the main view.
   */
  public static void showMainView() {
    UI.getCurrent().navigate(MainView.class);
  }
}
