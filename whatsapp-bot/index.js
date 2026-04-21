const { Client, LocalAuth } = require('whatsapp-web.js');
const qrcode = require('qrcode-terminal');
const axios = require('axios');

const client = new Client({
    authStrategy: new LocalAuth({
        dataPath: './session'
    }),
    puppeteer: {
        headless: false,
        args: [
            '--no-sandbox',
            '--disable-setuid-sandbox',
            '--disable-dev-shm-usage'
        ]
    }
});

client.on('qr', qr => {
    console.log('Escaneie o QR Code:');
    qrcode.generate(qr, { small: true });
});

client.on('ready', () => {
    console.log('Bot conectado ao WhatsApp!');
});

client.on('message_create', async message => {

    if (
        !message.body.startsWith('/analisar') &&
        !message.isForwarded
    ) return;

    console.log('Ativando análise:', message.body);

    let textoParaAnalise = message.body;

    if (message.body.startsWith('/analisar')) {
        textoParaAnalise = message.body.replace('/analisar', '').trim();
    }

    if (!textoParaAnalise) {
        console.log('Mensagem vazia');
        return;
    }

    try {
        const response = await axios.post('http://localhost:8080/analisar', {
            mensagem: textoParaAnalise
        });

        await message.reply(response.data.resposta);

    } catch (error) {
        console.error('Erro:', error.message);
    }
});
client.initialize();