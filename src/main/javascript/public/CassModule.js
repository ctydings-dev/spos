class CassModule extends BaseModule {

    constructor(name) {
        super(name);
        this.addCommands();
        this.last = null;
    }


    setLast(toSet) {
        this.last = toSet;
    }

    getLast() {
        return this.last;
    }


    setCustomer(toSet) {
        this.setLast(toSet);
        this.customer = toSet;
    }

    getCustomer() {
        return this.customer;
    }

    addCommands() {
        this.cmds = {};

        var caller = this.createGetCustomerCommand();

        this.cmds[caller.getName().trim().toUpperCase()] = caller;
        caller = this.createGetHistoricSaleCommand();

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
            cmd = cmd.substring(index);
            index = cmd.indexOf(' ');
            if (argCounter < 0) {
                cmdName = sub;
            } else {
                args[argCounter] = sub;
            }

            argCounter++;

        }


        if (argCounter < 0) {
            cmdName = cmd;
        } else {
            args[argCounter] = cmd;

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

    getSaleURL() {
        return this.getBaseURL() + 'sales/';
    }


    createGetCustomerCommand() {
        var cmd = {

            checkArgs: function (args) {

                return args.length = 1;

            },
            getName: function () {
                return 'GET_CUSTOMER';
            },
            execute: function (code) {
                var url = this.getCaller().getCustomerURL() + 'code?code=' + code;
                var caller = this.getCaller();
                fetch('http://localhost:8080/api/customers/code?code=' + code[0])
                    .then(response => response.json())
                    .then(data => {
                        if (data.code == undefined) {
                            caller.printAlertText('No customer found!');
                            return;
                        }
                        var cols = ['Code', 'First Name', 'Middle Name', 'Last Name', 'Key'];
                        var table = new TextTable(cols);
                        table.setCell(0, 0, data.code);
                        table.setCell(0, 1, data.firstName);
                        table.setCell(0, 2, data.middleName);
                        table.setCell(0, 3, data.lastName);
                        table.setCell(0, 4, data.key);
                        caller.printTable(table);
                        caller.setCustomer(data.code);

                    });
            },
            caller: this,
            getCaller: function () {
                return this.caller;
            }
        }


        return cmd;

    }


    createGetHistoricSaleCommand() {
        var cmd = {

            checkArgs: function (args) {

                return args.length = 1;

            },
            getName: function () {
                return 'VIEW_SALE';
            },
            execute: function (code) {
                var url = this.getCaller().getSaleURL() + 'code?code=' + code[0].trim().toUpperCase();
                var caller = this.getCaller();
                fetch(url)
                    .then(response => response.json())
                    .then(data => {
                        if (data.code == undefined) {
                            caller.printAlertText('No sale found!');
                            return;
                        }

                        caller.printText('');
                        caller.printText("Historic Sale " + data.code);


                        if (data.isPO === true) {
                            caller.printText('This is a PO! Please view items accordingly!');
                        }


                        caller.printText("Name:         " + data.name);
                        caller.printText("Buyer:        " + data.buyer.code);
                        caller.printText("Time:         " + data.time);
                        caller.printText('# of Items:   ' + data.items.length);
                        var cols = ['SKU', 'Qty', 'Price', 'Adj', 'Buyer', 'Type'];
                        var table = new TextTable(cols);

                        for (var index = 0; index < data.items.length; index++) {
                            var item = data.items[index];
                            table.setCell(index, 0, item.invAction.skuPrice.sku.sku);
                            table.setCell(index, 1, item.invAction.qty);
                            table.setCell(index, 2, item.invAction.skuPrice.price);
                            table.setCell(index, 3, item.invAction.adjustment);
                            table.setCell(index, 4, item.invAction.destination.customer.code);
                            table.setCell(index, 5, item.invAction.type);

                        }
                        caller.printTable(table);


                    });
            },
            caller: this,
            getCaller: function () {
                return this.caller;
            }
        }


        return cmd;

    }

    createGetHistoricSaleCommand() {
        var cmd = {

            checkArgs: function (args) {

                return args.length = 1;

            },
            getName: function () {
                return 'CUSTOMER_SALES';
            },
            execute: function (code) {

                var param = {
                    code: code[0]
                };


                var url = this.getCaller().getSaleURL() + 'customer?customer=' + param
                var caller = this.getCaller();
                fetch(url)
                    .then(response => response.json())
                    .then(data => {
                        if (data.code == undefined) {
                            caller.printAlertText('No sale found!');
                            return;
                        }

                        caller.printText('');
                        caller.printText("Historic Sale " + data.code);


                        if (data.isPO === true) {
                            caller.printText('This is a PO! Please view items accordingly!');
                        }


                        caller.printText("Name:         " + data.name);
                        caller.printText("Buyer:        " + data.buyer.code);
                        caller.printText("Time:         " + data.time);
                        caller.printText('# of Items:   ' + data.items.length);
                        var cols = ['SKU', 'Qty', 'Price', 'Adj', 'Buyer', 'Type'];
                        var table = new TextTable(cols);

                        for (var index = 0; index < data.items.length; index++) {
                            var item = data.items[index];
                            table.setCell(index, 0, item.invAction.skuPrice.sku.sku);
                            table.setCell(index, 1, item.invAction.qty);
                            table.setCell(index, 2, item.invAction.skuPrice.price);
                            table.setCell(index, 3, item.invAction.adjustment);
                            table.setCell(index, 4, item.invAction.destination.customer.code);
                            table.setCell(index, 5, item.invAction.type);

                        }
                        caller.printTable(table);


                    });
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