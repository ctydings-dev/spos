createBase = function (caller, name) {
    var ret = {
        name: name,
        getName: function () {
            return this.name;
        },
        caller: caller,
        getCaller: function () {
            return this.caller;
        },
        getHelp: function () {
            this.getCaller().printText('No help available!');
        }


    }
    return ret;


}

createGetHistoricSaleCommand = function (caller) {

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
        caller: caller,
        getCaller: function () {
            return this.caller;
        }
    }
    return cmd;
}


createGetCustomerCommand = function (caller) {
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
                    var cols = ['Code', 'First Name', 'Middle Name', 'Last Name'];
                    var table = new TextTable(cols);
                    table.setCell(0, 0, data.code);
                    table.setCell(0, 1, data.firstName);
                    table.setCell(0, 2, data.middleName);
                    table.setCell(0, 3, data.lastName);
                    caller.printTable(table);
                    caller.setCustomer(data);
                    caller.printText("");
                    caller.printText("Sales");
                    cols = ['Code', 'Date', '# Items', 'Total Cost'];
                    table = new TextTable(cols);
                    for (var index in data.sales) {
                        var sale = data.sales[index];
                        table.setCell(index, 0, sale.code);
                        table.setCell(index, 1, sale.time);
                        table.setCell(index, 2, sale.totalItems);
                        table.setCell(index, 3, sale.totalPrice);


                    }
                    caller.printTable(table);

                });
        },
        caller: caller,
        getCaller: function () {
            return this.caller;
        }
    }


    return cmd;

}

createSaveCustomerCommand = function (caller) {
    var ret = createSearchCustomer(caller);

    ret.getName = function () {
        return 'SAVE_CUSTOMER';
    };

    ret.execute = function (args) {


        if (this.getCaller().getSavedValue('NEW_CUSTOMER') == false) {
            this.getCaller().printAlert('No customer has been created yet!');

            return;
        }


        var param = this.getCaller().getSavedValue('NEW_CUSTOMER');
        const cleanParams = Object.fromEntries(
            Object.entries(param).filter(([_, v]) => v != null)
        );

        const queryString = new URLSearchParams(cleanParams).toString();
        const url = `${this.getCaller().getCustomerURL()}create?${queryString}`;
        var caller = this.getCaller();
        fetch(url, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(cleanParams)
        })
            .then(response => response.json())
            .then(data => {
                if (data.code !== null && data.code !== undefined) {
                    caller.printText('Customer Added! - ' + data.code);
                    caller.setSavedValue('CUSTOMER');
                    return;
                }
                caller.printErrorText("Error: " + data.error);


            });
    };
    return ret;
}

createAddCustomerCommand = function (caller) {

    var cmd = createBase(caller, 'CREATE_CUSTOMER');


    cmd.processName = function (name) {

        name = name.trim().toUpperCase();

        if (name === 'CODE') {
            return 'code';
        }

        if (name === 'FIRSTNAME') {
            return 'firstName';
        }
        if (name === 'FNAME') {
            return 'firstName';
        }

        if (name === 'FIRST_NAME') {
            return 'firstName';
        }


        if (name === 'MIDDLENAME') {
            return 'middleName';
        }
        if (name === 'MNAME') {
            return 'middleName';
        }

        if (name === 'MIDDLE_NAME') {
            return 'middleName';
        }


        if (name === 'LASTNAME') {
            return 'lastName';
        }
        if (name === 'LNAME') {
            return 'lastName';
        }

        if (name === 'L_NAME') {
            return 'lastName';
        }
        return false;
    };


    cmd.execute = function (args) {

        var param = {};

        for (var index = 0; index < args.length - 1; index += 2) {

            var name = args[index];
            var value = args[index + 1];
            name = this.processName(name);
            if (name === false) {
                this.getCaller().printAlertText(args[index] + ' is not a valid parameter!');
                return;
            }
            param[name] = value;
        }

        this.getCaller().setSavedValue('NEW_CUSTOMER', param);


        this.getCaller().printText("New Customer Added! Remember to save!");
        this.getCaller().printText("First Name: " + param.firstName);
        this.getCaller().printText('Middle Name: ' + param.middleName);
        this.getCaller().printText('Last Name: ' + param.lastName);
        this.getCaller().printText('Code(Optional): ' + param.code);


    }


    return cmd
}


createGetSkuCommand = function (caller) {

    var cmd = createBase(caller, 'GET_SKU');


    cmd.execute = function (args) {

        var param = {};
        param.owner = this.getCaller().getSavedValue('STORE').code;

        if (this.getCaller().hasSavedValue('SKU') == true) {
            param.sku = caller.getSavedValue('SKU');
        }

        if (args.length > 0) {
            param.sku = args[0];
        }


        const cleanParams = Object.fromEntries(
            Object.entries(param).filter(([_, v]) => v != null)
        );

        const queryString = new URLSearchParams(cleanParams).toString();
        const url = `${this.getCaller().getSkuURL()}info?${queryString}`;
        var caller = this.getCaller();
        fetch(url)
            .then(response => response.json())
            .then(data => {
                if (data.code == undefined) {
                    caller.printAlertText('No customer found!');
                    return;
                }
            });
    }
    return cmd
}


createSearchSkuCommand = function (caller) {

    var cmd = createBase(caller, 'SEARCH_SKU');


    cmd.execute = function (args) {

        var param = {};
        param.sku = args[0];


        const cleanParams = Object.fromEntries(
            Object.entries(param).filter(([_, v]) => v != null)
        );

        const queryString = new URLSearchParams(cleanParams).toString();
        const url = `${this.getCaller().getSkuURL()}search?${queryString}`;
        var caller = this.getCaller();
        fetch(url)
            .then(response => response.json())
            .then(data => {
                if (data == undefined) {
                    caller.printAlertText('No skus found!');
                    return;
                }

                var cols = ['SKU', 'Description'];
                var table = new TextTable(cols);

                for (var index = 0; index < data.length; index++) {
                    table.setCell(index, 0, data[index].sku);
                    table.setCell(index, 1, data[index].description)
                }


                caller.printTable(table);

                if (data.length == 1) {
                    caller.setSavedValue(data[index], 'SKU');


                }


            });
    }
    return cmd
}


createSearchCustomer = function (caller) {
    var cmd = {

        checkArgs: function (args) {

            return args.length % 2 === 0;

        },
        getName: function () {
            return 'SEARCH_CUSTOMER';
        },

        processName: function (name) {

            name = name.trim().toUpperCase();

            if (name === 'CODE') {
                return 'code';
            }

            if (name === 'FIRSTNAME') {
                return 'firstName';
            }
            if (name === 'FNAME') {
                return 'firstName';
            }

            if (name === 'FIRST_NAME') {
                return 'firstName';
            }


            if (name === 'MIDDLENAME') {
                return 'middleName';
            }
            if (name === 'MNAME') {
                return 'MiddleName';
            }

            if (name === 'MIDDLE_NAME') {
                return 'middleName';
            }


            if (name === 'LASTNAME') {
                return 'lastName';
            }
            if (name === 'LNAME') {
                return 'lastName';
            }

            if (name === 'L_NAME') {
                return 'lastName';
            }


            return false;
        },


        execute: function (args) {

            var param = {};

            for (var index = 0; index < args.length; index += 2) {

                var name = this.processName(args[index]);

                if (name === false) {
                    this.getCaller().printAlertText(args[index] + ' is not a valid customer search parameter!');
                    return;
                }

                param[name] = args[index + 1];
            }

            const cleanParams = Object.fromEntries(
                Object.entries(param).filter(([_, v]) => v != null)
            );

            const queryString = new URLSearchParams(cleanParams).toString();
            const url = `${this.getCaller().getCustomerURL()}search?${queryString}`;
            var caller = this.getCaller();
            fetch(url)
                .then(response => response.json())
                .then(data => {
                    if (data == undefined) {
                        caller.printAlertText('No customers found!');
                        return;
                    }
                    var cols = ['Code', 'First Name', 'Middle Name', 'Last Name'];
                    var table = new TextTable(cols);

                    for (var index = 0; index < data.length; index++) {
                        var item = data[index];
                        if (index === 0) {
                            caller.setSavedValue('CUSTOMER', item.code);
                        }
                        table.setCell(index, 0, item.code);
                        table.setCell(index, 1, item.firstName);
                        table.setCell(index, 2, item.middleName);
                        table.setCell(index, 3, item.lastName);
                    }
                    caller.printTable(table);


                });
        },
        caller: caller,
        getCaller: function () {
            return this.caller;
        }
    }


    return cmd;

}