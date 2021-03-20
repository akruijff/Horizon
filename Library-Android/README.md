# Horizon-Library-Android
The library project provides support for Horizon Android plugins.

## Installation
Setting up the library is pretty straightforward. All you need todo is to include one dependency.

```
Group ID: org.mazarineblue.horizon
Artifact: Horizon-Library-Android
Version:  0.1.0-SNAPSHOT
```

Please see the
[MVN Repository](https://mvnrepository.com/artifact/org.mazarineblue.horizon/Horizon-Library-Android/) for more information.

## Usage
This library used in conjunction with the [general library](https://github.com/MazarineBlue/Horizon/blob/master/Library/README.md).
This library provides the plugin service class that any Android plugin must have.
The Horizon app sends screenshot to this service and the service sends the instructions back.
The service relays this data to the plugin.

Writing a service requires to pass a plugin using `Subscriber<Plugin>` as follows.
```java
import org.mazarineblue.horizon.lib.android.*;

public class MainService extends HorizonService {
    public MainService() {
        super(() -> new MyPlugin());
    }
}
```

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

Please make sure to update tests as appropriate.

## Licence
[BSD-3-Clause](http://opensource.org/licenses/BSD-3-Clause)
