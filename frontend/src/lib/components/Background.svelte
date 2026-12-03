<script lang="ts">
    let bubble: HTMLDivElement | null = $state(null);

    function mouseMove(event: MouseEvent) {
        if (!bubble) return;
        setTimeout(() => {
            const x = event.clientX;
            const y = event.clientY;

            bubble.style.left = x + 'px';
            bubble.style.top = y + 'px';
        }, 80);
    }
</script>

<svelte:window on:mousemove={(e) => mouseMove(e)} />

<div bind:this={bubble} class="p-24 blur-3xl bg-primary/30 fixed -translate-x-1/2 -translate-y-1/2 -z-10"></div>
