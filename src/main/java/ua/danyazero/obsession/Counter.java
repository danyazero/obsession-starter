package ua.danyazero.obsession;

import ua.danyazero.obsession.api.Page;
import ua.danyazero.obsession.api.State;
import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.*;
import static ua.danyazero.obsession.api.style.Css.*;

@Page(path = "/", title = "Counter", head = Head.class)
public class Counter implements ReactiveComponent {

    @State
    int value = 0;

    @Override
    public ReactiveView render() {
        return div(it -> it.style(wrapper),
                new Frame(value,
                        div(it -> it.style(row),
                                button(it -> it.style(crement).onClick(() -> value--), Text.of("-")),
                                span(it -> it.style(counterValue), Text.of(value)),
                                button(it -> it.style(crement).onClick(() -> value++), Text.of("+"))
                        )
                ),
                button(it -> it.style(resetButton).onClick(() -> value = 0), Text.of("reset"))
        );
    }

    final Style wrapper = s -> s
            .position(Position.FIXED)
            .top(px(0))
            .right(px(0))
            .bottom(px(0))
            .left(px(0))
            .display(Display.FLEX)
            .flexDirection(FlexDirection.COLUMN)
            .justifyContent(JustifyContent.CENTER)
            .alignItems(AlignItems.CENTER)
            .gap(px(24))
            .backgroundColor(hex("#1b2430"))
            .fontFamily(family("Share Tech Mono"), GenericFamily.MONOSPACE);

    final Style row = s -> s
            .display(Display.FLEX)
            .alignItems(AlignItems.CENTER)
            .gap(px(20));

    final Style button = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .backgroundColor(rgba(0, 0, 0, 0))
            .fontFamily(CssWide.INHERIT)
            .cursor(Cursor.POINTER);

    final Style crement = s -> s
            .include(button)
            .width(px(70))
            .height(px(70))
            .border(px(1), BorderStyle.SOLID, hex("#a5c9ca"))
            .color(hex("#a5c9ca"))
            .fontSize(px(28))
            .when(value > 0,
                    st -> st
                            .hover(h -> h
                                    .borderColor(hex("#adff2f"))
                                    .color(hex("#adff2f"))
                            ),
                    st -> st
                            .hover(h -> h
                                    .borderColor(hex("#ff4500"))
                                    .color(hex("#ff4500"))
                            )
            );

    final Style counterValue = s -> s
            .minWidth(px(140))
            .textAlign(TextAlign.CENTER)
            .fontSize(px(64))
            .when(value > 0,
                    st -> st.color(hex("#adff2f")),
                    st -> st.color(hex("#ff4500"))
            );

    final Style resetButton = s -> s
            .include(button)
            .display(Display.FLEX)
            .alignItems(AlignItems.CENTER)
            .gap(px(8))
            .padding(px(8), px(18))
            .border(px(1), BorderStyle.SOLID, rgba(165, 201, 202, 0.4))
            .color(hex("#a5c9ca"))
            .fontSize(px(13))
            .custom("letter-spacing", "2px")
            .textTransform(TextTransform.UPPERCASE)
            .hover(st -> st
                    .borderColor(hex("#a5c9ca"))
                    .color(hex("#1b2430"))
                    .backgroundColor(hex("#a5c9ca"))
            );
}
