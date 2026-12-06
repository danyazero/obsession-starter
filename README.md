# obsession-starter

The smallest [Obsession](https://github.com/danyazero/obsession) application: a counter on one
page. Clone it to start a new project.

![The counter in the browser](docs/demo.gif)

## Run it

You need Java 21.

```bash
git clone https://github.com/danyazero/obsession-starter.git
cd obsession-starter
./gradlew bootRun
```

Open http://localhost:8080. Change the code, run `./gradlew bootRun` again, and reload the page.

## What is inside

- `Counter.java`: the page. It keeps the value in a `@State` field, changes it in `onClick(...)`,
  and changes its colors with `when(...)` in its styles.
- `Frame.java`: a component that takes other elements as its content and draws a frame around them.
- `Head.java`: a static component that adds a web font to the `<head>` of the page.
