# Horizon-Library
The library project provides support for Horizon plugins.

## Installation
Setting up the library is pretty straightforward. All you need todo is to include one dependency.

```
Group ID: org.mazarineblue.horizon
Artifact: Horizon-Library
Version:  0.1.0-SNAPSHOT
```

Please see the
[MVN Repository](https://mvnrepository.com/artifact/org.mazarineblue.horizon/Horizon-Library/) for more information.

## Usage
This library provides the plugin interface that any plugin should implement.
The interface is called to analyse a screenshot and converts it into an array of instructions. 
A screenshot can be queried for its content, clipped, edited, combined with another screenshot and searched if and where a template is within the screenshot.
The instructions are created using the static methods within this class.

These are two types of plugins. First, server plugins make use of the Java Service Provider Interface and require that the plugin interface is implemented.
Finally, Android plugins require some additional code. 

Writing a plugin requires to implement the plugin interface as follows.
```java
import org.mazarineblue.horizon.lib.instruction.*;
import org.mazarineblue.horizon.lib.plugin.*;
import org.mazarineblue.horizon.lib.screenshot.*;

public class MyPlugin extends AbstractPlugin {
    @Override
    public String name() {
        return "My plugin";
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        // Your code here
    }
}
```

For Server plugins, you can also include the project [Horizion-Library-Server](https://github.com/MazarineBlue/Horizon/blob/master/Library-Server/README.md).

For Android plugins, you also need to include the project [Horizion-Library-Android](https://github.com/MazarineBlue/Horizon/blob/master/Library-Android/README.md).

### Best practices
- Keep the plugin generic
- Provide a default constructor
- Use the strategy pattern any time you need to call platform specific code.

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

Please make sure to update tests as appropriate.

## Licence
[BSD-3-Clause](http://opensource.org/licenses/BSD-3-Clause)
