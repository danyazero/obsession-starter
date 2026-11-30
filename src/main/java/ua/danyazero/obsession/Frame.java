package ua.danyazero.obsession;

import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.BorderStyle;
import ua.danyazero.obsession.api.style.BoxSizing;
import ua.danyazero.obsession.api.style.Position;
import ua.danyazero.obsession.api.style.Style;
import ua.danyazero.obsession.api.view.ReactiveChild;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.div;
import static ua.danyazero.obsession.api.style.Css.*;

public class Frame implements ReactiveComponent {
    int value;
    ReactiveChild child;

    public Frame(int value, ReactiveChild child) {
        this.value = value;
        this.child = child;
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(frame),
                child,
                div(it -> it.style(cornerTl)),
                div(it -> it.style(cornerTr)),
                div(it -> it.style(cornerBl)),
                div(it -> it.style(cornerBr))
        );
    }

    final Style frame = s -> s
            .position(Position.RELATIVE)
            .padding(px(30), px(40))
            .border(px(1), BorderStyle.SOLID, rgba(165, 201, 202, 0.25));

    final Style corner = s -> s
            .position(Position.ABSOLUTE)
            .boxSizing(BoxSizing.BORDER_BOX)
            .width(px(20))
            .height(px(20))
            .when(value > 0,
                    st -> st.border(px(2), BorderStyle.SOLID, hex("#adff2f")),
                    st -> st.border(px(2), BorderStyle.SOLID, hex("#ff4500")));

    final Style cornerTl = s -> s
            .include(corner).top(px(-2))
            .left(px(-2))
            .borderRight(BorderStyle.NONE)
            .borderBottom(BorderStyle.NONE);

    final Style cornerBl = s -> s
            .include(corner)
            .bottom(px(-2))
            .left(px(-2))
            .borderRight(BorderStyle.NONE)
            .borderTop(BorderStyle.NONE);

    final Style cornerTr = s -> s
            .include(corner)
            .top(px(-2))
            .right(px(-2))
            .borderLeft(BorderStyle.NONE)
            .borderBottom(BorderStyle.NONE);

    final Style cornerBr = s -> s
            .include(corner)
            .bottom(px(-2))
            .right(px(-2))
            .borderLeft(BorderStyle.NONE)
            .borderTop(BorderStyle.NONE);
}
