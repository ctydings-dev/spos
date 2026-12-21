class CassModule extends BaseModule {

    constructor(name) {
        super(name);
        this.addCommands();
        this.savedValues = {};
    }


    hasSavedValue(value) {
        value = (value + '').trim().toUpperCase();
        return this.savedValues[value] !== null && this.savedValues[value] !== undefined;
    }

    getSavedValue(value) {
        value = (value + '').trim().toUpperCase();
        return this.savedValues[value];
    }

    setSavedValue(value, toSet) {
        value = (value + '').trim().toUpperCase();
        this.savedValues[value] = toSet;
    }


    setLast(toSet) {
        this.setSavedValue('last', toSet);
    }

    getLast() {
        return this.getSavedValue('last');
    }


    setCustomer(toSet) {
        this.setLast(toSet);
        this.setSavedValue('customer', toSet);
    }

    getCustomer() {
        return this.getSavedValue('customer');
    }


    processArg(toProcess) {

        toProcess = toProcess.trim();

        if (toProcess.substring(0, 1) === '"' || toProcess.substring(0, 1) === "'") {
            return toProcess;
        }

        if (this.hasSavedValue(toProcess) === true) {
            return this.getSavedValue(toProcess);
        }

        return toProcess;


    }

    printTable(toPrint) {
        super.printTable(toPrint);
    }

    addCommands() {
        this.cmds = {};

        var caller = createGetCustomerCommand(this);

        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = createGetHistoricSaleCommand(this);
        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = createSearchCustomer(this);
        this.cmds[caller.getName().trim().toUpperCase()] = caller;

        caller = this.createSaveCommand();
        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = this.createPrintCommand();
        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = createAddCustomerCommand(this);
        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = createSaveCustomerCommand(this);
        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = createGetSkuCommand(this);
        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = createSearchSkuCommand(this);
        this.cmds[caller.getName().trim().toUpperCase()] = caller;


    }

    activate(caller) {
    }

    getDatabase() {
        return this.db;
    }

    execute(cmd) {

        var args = [];

        var argCounter = -1;
        var cmdName = '';


        cmd = cmd.trim();
        var index = cmd.indexOf(' ');

        while (index > 0) {
            var sub = cmd.substring(0, index).trim();
            cmd = cmd.substring(index).trim();
            index = cmd.indexOf(' ');
            if (argCounter < 0) {
                cmdName = sub;
            } else {
                args[argCounter] = this.processArg(sub);
            }

            argCounter++;

        }


        if (argCounter < 0) {
            cmdName = cmd;
        } else {
            args[argCounter] = this.processArg(cmd);

        }

        this.executeCommand(cmdName, args);


    }

    executeCommand(name, args) {

        name = name.trim().toUpperCase();
        if (this.cmds[name] == null || this.cmds[name] == undefined) {


            throw name + ' is not a CASS command!';
        }


        this.cmds[name].execute(args);
    }


    getBaseURL() {
        return 'http://localhost:8080/api/';
    }

    getCustomerURL() {
        return this.getBaseURL() + 'customers/';
    }

    getSkuURL() {
        return this.getBaseURL() + "skus/";
    }

    getSaleURL() {
        return this.getBaseURL() + 'sales/';
    }


    createSaveCommand() {
        var cmd = {

            checkArgs: function (args) {

                return args.length = 1 || args.length == 2;

            },
            getName: function () {
                return 'SAVE';
            },
            execute: function (args) {
                var name = args[0];
                var value = this.getCaller().getLast();


                if (args.length == 2) {
                    value = args[1];
                    this.getCaller().printText('Vale set for ' + name);

                } else {
                    this.getCaller().printText('Last value set for ' + name);
                }

                this.getCaller().setSavedValue(name, value);
            },
            caller: this,
            getCaller: function () {
                return this.caller;
            }
        }


        return cmd;

    }


    createPrintCommand() {
        var cmd = {

            checkArgs: function (args) {

                return args.length = 1 || args.length == 2;

            },
            getName: function () {
                return 'PRINT';
            },
            execute: function (args) {

                for (var arg in args) {

                    this.getCaller().printText(args[arg]);
                }


            },
            caller: this,
            getCaller: function () {
                return this.caller;
            }
        }


        return cmd;

    }


    getWidth() {

        return this.getCaller().getTerminal().getArea().getWidth() - 20;
    }

    getHeight() {

        throw 0;
    }


}