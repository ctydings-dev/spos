const express = require('express');
const path = require('path');
const cors = require('cors');
const app = express();
const port = 3000;

// Serve all static files in the 'public' folder
app.use(express.static(path.join(__dirname, 'public')));

app.listen(port, () => {
    console.log(`Server running at http://localhost:${port}`);
});
