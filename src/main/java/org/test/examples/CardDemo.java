package org.test.examples;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.NativeButton;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.popover.PopoverPosition;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.theme.lumo.LumoIcon;
import com.vaadin.flow.theme.lumo.LumoUtility;
import org.jetbrains.annotations.NotNull;

@PageTitle("Card")
@AnonymousAllowed
@Route("")
public class CardDemo extends VerticalLayout {

    private TextField cardTitleInput;
    private TextField cardSubtitleInput;
    private Checkbox variantCoverMedia;
    private Checkbox variantStetchMedia;
    private Checkbox horizontalOrientation;
    private Card card1;
    private Card card2;
    private Card card3;
    private Checkbox customStyles;

    public CardDemo() {
        initView();
    }

    @NotNull
    private static VerticalLayout createPopoverActions() {
        VerticalLayout popoverContent = new VerticalLayout();
        popoverContent.setPadding(false);
        popoverContent.setSpacing(false);
        Button view = new Button("View");
        view.setSuffixComponent(LumoIcon.EYE.create());
        view.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        view.setWidthFull();
        Button remove = new Button("Remove");
        remove.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY);
        remove.setSuffixComponent(LumoIcon.CROSS.create());
        remove.setWidthFull();
        popoverContent.add(view, remove);
        return popoverContent;
    }

    protected void initView() {
        cardTitleInput = new TextField("Card Title");
        cardTitleInput.setValue("Card");
        cardSubtitleInput = new TextField("Card Subtitle");
        cardSubtitleInput.setValue("Subtitle");
        variantCoverMedia = new Checkbox("Cover Media");
        variantStetchMedia = new Checkbox("Stretch Media");
        horizontalOrientation = new Checkbox("Horizontal");
        customStyles = new Checkbox("Custom styles");

        addCardDemo();
        addLinks();
    }

    private HorizontalLayout addCardSettings() {
        cardTitleInput.addValueChangeListener(event -> {
            card1.setTitle(event.getValue());
            card2.setTitle(event.getValue());
            card3.setTitle(event.getValue());
        });

        cardSubtitleInput.addValueChangeListener(event -> {
            card1.setSubtitle(new Span(event.getValue()));
            card2.setSubtitle(new Span(event.getValue()));
            card3.setSubtitle(new Span(event.getValue()));
        });
        variantCoverMedia.addValueChangeListener(event -> {
            if (event.getValue()) {
                card1.addThemeVariants(CardVariant.LUMO_COVER_MEDIA);
                card2.addThemeVariants(CardVariant.LUMO_COVER_MEDIA);
                card3.addThemeVariants(CardVariant.LUMO_COVER_MEDIA);
            } else {
                card1.removeThemeVariants(CardVariant.LUMO_COVER_MEDIA);
                card2.removeThemeVariants(CardVariant.LUMO_COVER_MEDIA);
                card3.removeThemeVariants(CardVariant.LUMO_COVER_MEDIA);
            }
        });
        variantStetchMedia.addValueChangeListener(event -> {
            if (event.getValue()) {
                card1.addThemeVariants(CardVariant.LUMO_STRETCH_MEDIA);
                card2.addThemeVariants(CardVariant.LUMO_STRETCH_MEDIA);
                card3.addThemeVariants(CardVariant.LUMO_STRETCH_MEDIA);
            } else {
                card1.removeThemeVariants(CardVariant.LUMO_STRETCH_MEDIA);
                card2.removeThemeVariants(CardVariant.LUMO_STRETCH_MEDIA);
                card3.removeThemeVariants(CardVariant.LUMO_STRETCH_MEDIA);
            }
        });
        horizontalOrientation.addValueChangeListener(event -> {
            if (event.getValue()) {
                card1.addThemeVariants(CardVariant.LUMO_HORIZONTAL);
                card2.addThemeVariants(CardVariant.LUMO_HORIZONTAL);
                card3.addThemeVariants(CardVariant.LUMO_HORIZONTAL);
            } else {
                card1.removeThemeVariants(CardVariant.LUMO_HORIZONTAL);
                card2.removeThemeVariants(CardVariant.LUMO_HORIZONTAL);
                card3.removeThemeVariants(CardVariant.LUMO_HORIZONTAL);
            }
        });
        customStyles.addValueChangeListener(event -> {
            if (event.getValue()) {
                card1.addClassName("custom-styles");
                card2.addClassName("custom-styles");
                card3.addClassName("custom-styles");
            } else {
                card1.removeClassName("custom-styles");
                card2.removeClassName("custom-styles");
                card3.removeClassName("custom-styles");
            }
        });

        HorizontalLayout cardSettings = new HorizontalLayout();
        cardSettings.add(cardTitleInput, cardSubtitleInput, variantCoverMedia, variantStetchMedia, horizontalOrientation, customStyles);
        return cardSettings;
    }

    private void addCardDemo() {
        Image image1 = new Image("/images/image1.jpg", "Frozen lake");
        card1 = createCard(image1);
        Popover popover1 = new Popover();
        popover1.add(createPopoverActions());

        Image image2 = new Image("/images/image2.jpg", "Nordic lights");
        card2 = createCard(image2);
        Popover popover2 = new Popover();
        popover2.add(createPopoverActions());

        Image image3 = new Image("/icons/icon.png", "Icon");
        image3.setHeight("64px");
        image3.setWidth("64px");
        card3 = createCard(image3);
        Popover popover3 = new Popover();
        popover3.add(createPopoverActions());

        HorizontalLayout row = new HorizontalLayout();
        row.setAlignItems(FlexComponent.Alignment.START);
        row.add(addPopoverMenu(card1, popover1), addPopoverMenu(card2, popover2), addPopoverMenu(card3, popover3));

        add(addCardSettings(), row);
    }

    @NotNull
    private Card createCard(Image image) {
        Card card = new Card();
        card.setMaxWidth("400px");

        card.setMedia(image);
        card.setTitle(cardTitleInput.getValue());
        card.setSubtitle(new Span(cardSubtitleInput.getValue()));
        Icon icon = new Icon(VaadinIcon.ELLIPSIS_DOTS_H);
        icon.setSize("16px");
        icon.addClassName(LumoUtility.TextColor.TERTIARY);
        card.setHeaderSuffix(icon);
        card.add("Lapland is the northern-most region of Finland and an active outdoor destination.");

        Div footerContent = new Div(new Span("Last update: 5h ago"));
        footerContent.setWidth("100%");
        footerContent.addClassNames(LumoUtility.Background.CONTRAST_10, LumoUtility.Padding.Vertical.SMALL, LumoUtility.Padding.Horizontal.MEDIUM);
        card.addToFooter(footerContent);

        return card;
    }

    private NativeButton addPopoverMenu(Card card, Popover popover) {
        NativeButton nb = new NativeButton();
        nb.add(card);

        popover.setTarget(nb);
        popover.setPosition(PopoverPosition.BOTTOM);
        add(popover);
        return nb;
    }

    private void addLinks() {
        Span title = new Span("Card component: ");
        Anchor link = new Anchor("https://vaadin.com/docs/latest/components/card", "Vaadin Docs");

        add(new Div(title, link));
    }

}
