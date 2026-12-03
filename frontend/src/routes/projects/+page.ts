import type { PageLoad } from './$types';

export const load: PageLoad = async () => {
    await sleep(2500);
};

async function sleep(ms: number): Promise<void> {
    return new Promise((resolve) => setTimeout(resolve, ms));
}
